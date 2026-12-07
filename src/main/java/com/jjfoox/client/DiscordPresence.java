package com.jjfoox.client;
import net.minecraft.client.Minecraft;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.*;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
/** Local Discord desktop RPC. No account token, server address or player name is transmitted. */
public final class DiscordPresence {
 public static boolean enabled=false;
 private static String applicationId="";
 private static long next=0;
 private static final long started=System.currentTimeMillis()/1000;
 private static final ExecutorService worker=Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r,"Dodo Discord RPC");t.setDaemon(true);return t;});
 private static Future<?> pending;
 private static RandomAccessFile pipe;
 private static String connectedId="";
 static void load(Properties p){enabled=Boolean.parseBoolean(p.getProperty("discord.enabled","false"));applicationId=p.getProperty("discord.applicationId","").trim();}
 static void save(Properties p){p.setProperty("discord.enabled",""+enabled);p.setProperty("discord.applicationId",applicationId);}
 static void tick(Minecraft c){long now=System.currentTimeMillis();if(now<next||pending!=null&&!pending.isDone())return;next=now+15000;boolean on=enabled&&applicationId.matches("[0-9]{17,22}")&&System.getProperty("os.name","").toLowerCase().contains("win");String id=applicationId;String state=c.level==null?"En el menu principal":c.hasSingleplayerServer()?"En un mundo individual":"En multijugador";pending=worker.submit(()->{try{if(!on){clear();return;}if(pipe==null||!connectedId.equals(id)){clear();connect(id);}if(pipe!=null)activity(state);}catch(Exception e){close();}});}
 private static void connect(String id)throws IOException{for(int i=0;i<10;i++){try{pipe=new RandomAccessFile("\\\\.\\pipe\\discord-ipc-"+i,"rw");break;}catch(IOException ignored){}}if(pipe==null)return;JsonObject j=new JsonObject();j.addProperty("v",1);j.addProperty("client_id",id);send(0,j.toString());JsonObject reply=receive();if(!"READY".equals(reply.has("evt")?reply.get("evt").getAsString():""))throw new IOException("Discord handshake failed");connectedId=id;}
 private static void send(int opcode,String json)throws IOException{byte[] bytes=json.getBytes(StandardCharsets.UTF_8);byte[] header=ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putInt(opcode).putInt(bytes.length).array();pipe.write(header);pipe.write(bytes);}
 private static JsonObject receive()throws IOException{for(int n=0;n<8;n++){byte[] header=new byte[8];pipe.readFully(header);ByteBuffer b=ByteBuffer.wrap(header).order(ByteOrder.LITTLE_ENDIAN);int opcode=b.getInt(),size=b.getInt();if(size<0||size>1048576)throw new IOException("Invalid RPC frame");byte[] data=new byte[size];pipe.readFully(data);String payload=new String(data,StandardCharsets.UTF_8);if(opcode==3){send(4,payload);continue;}if(opcode!=1)throw new IOException("RPC closed");return JsonParser.parseString(payload).getAsJsonObject();}throw new IOException("No RPC response");}
 private static void command(JsonObject activity)throws IOException{JsonObject args=new JsonObject();args.addProperty("pid",ProcessHandle.current().pid());args.add("activity",activity==null?com.google.gson.JsonNull.INSTANCE:activity);JsonObject cmd=new JsonObject();cmd.addProperty("cmd","SET_ACTIVITY");cmd.addProperty("nonce",UUID.randomUUID().toString());cmd.add("args",args);send(1,cmd.toString());receive();}
 private static void activity(String state)throws IOException{JsonObject a=new JsonObject();a.addProperty("details","Minecraft 1.21.11");a.addProperty("state",state);JsonObject t=new JsonObject();t.addProperty("start",started);a.add("timestamps",t);command(a);}
 private static void clear(){if(pipe!=null){try{command(null);}catch(Exception ignored){}close();}}
 private static void close(){if(pipe!=null)try{pipe.close();}catch(IOException ignored){}pipe=null;connectedId="";}
}
