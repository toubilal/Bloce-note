package tou.bi.tools.blocnote;
import android.content.*;
import android.app.*;
import android.support.v4.app.*;
import android.graphics.*;
import android.widget.*;
import java.io.*;
import com.google.gson.*;
import java.lang.reflect.*;
import com.google.gson.reflect.*;
import java.util.*;
import android.util.*;
import android.support.v4.content.*;
import android.os.*;


public class MyReceiver extends BroadcastReceiver {
	private static final String TAG = "bootreceiver";
	ArrayList<ExampleItem> alarm_list;
    @Override
    public void onReceive(final Context context, Intent intent) {
		
		if(intent.getAction()!=null){
			if(intent.getAction().toString().equals(Intent.ACTION_BOOT_COMPLETED)){
				Toast.makeText(context,"Reboottttttttttt",Toast.LENGTH_LONG).show();
				Intent i =new Intent(context,tou.bi.tools.blocnote. bootreceiver.class);
				i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
				bootreceiver.enqueueWork(context,i);
			}
		}else{
		start_Alarme(context,intent);
		}
    }
	
	public boolean FileExists(String filename) {    
		File file = new File(filename);
		if(file.exists()){
			return true;
		}
		return false;
	}
	private void loadAlarm(Context context){
		alarm_list=new ArrayList<>();
		ArrayList<ExampleItem> alarm_list1 = null;
		SharedPreferences sharedPreferences =context. getSharedPreferences("shared preferences",context. MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("alarm2", null);
		if(json!=null){
			Type type = new TypeToken<ArrayList<ExampleItem>>() {}.getType();

			alarm_list1 = gson.fromJson(json, type);
		}
	if(alarm_list1!=null){
		alarm_list.addAll(alarm_list1);
	}
	}
	
	
	private String read(String filename,String path,Context context) {
        FileInputStream fis = null;
		String text ="";
		StringBuilder sb= null;
        try {
			File file = new File(path+filename);

			fis = new FileInputStream(file);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
			 sb=new StringBuilder();
            if((text=br.readLine())!=null){
				sb.append(text);
			}

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
		if(sb.toString().length()>40){   
			text=sb.substring(0,39);
		}
		if(text==null){text="   ";}

		return text;
	}
	private void delete_alarm(String id,Context context){
		loadAlarm(context);
		Toast.makeText(context,id+"////"+alarm_list.get(0).getAlarm1(),Toast.LENGTH_LONG).show();
		int g=0;
		while(g<alarm_list.size()){
		
			if(id.equals(alarm_list.get(g).getAlarm1())){
				alarm_list.remove(g);
				Toast.makeText(context,"delete",Toast.LENGTH_LONG).show();
			}else{
				g=g+1;
			}

		}
	}
	private void saveAlarme(Context context){
		SharedPreferences sharedPreferences = context.  getSharedPreferences("shared preferences",context. MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson=new Gson();
	    String json=gson.toJson(alarm_list);
		editor.putString("alarm2",json);
		editor.apply();

	}
	
	

	
	
	
	
	
	
	
private void start_Alarme(Context context,Intent intent){
	
	
	String id=intent.getStringExtra("id");
	String title= intent.getStringExtra("title");
	String path = intent.getStringExtra("path");
	long ID = Long.parseLong(id);

	if(FileExists(path+title)){
		String message= read(title,path,context);
		NotificationHalper notificationHelper = new NotificationHalper(context);
		NotificationCompat.Builder nb = notificationHelper.getChannelNotification(title,message);
		Intent i = new Intent(context, layouttext.class);
		i.putExtra("filename",title);
		i.putExtra("path", path);
		i.putExtra("load", true);
		PendingIntent pendingIntent =
			PendingIntent.getActivity(
			context,
			0,
			i,
			PendingIntent.FLAG_UPDATE_CURRENT

		);
		nb.setContentIntent(pendingIntent);
		notificationHelper.getManager().notify((int)ID, nb.build());
		
		//Toast.makeText(context,"notify",Toast.LENGTH_LONG).show();
	}

	delete_alarm(id,context);
	saveAlarme(context);
	
	
	
}
	
	
	
	
}
