package tou.bi.tools.blocnote;
import android.content.*;
import android.support.v4.app.*;
import com.google.gson.*;
import com.google.gson.reflect.*;
import java.lang.reflect.*;
import java.util.*;
import java.io.*;
import android.app.*;
import android.widget.*;
import android.os.*;
import android.util.*;
import android.os.PowerManager.*;
import android.support.annotation.*;

public class bootreceiver extends JobIntentService
{
	static void enqueueWork(Context context, Intent work) {
        enqueueWork(context, bootreceiver.class, 123, work);
    }

	@Override
	protected void onHandleWork(Intent p1)
	{
		//Toast.makeText(getApplicationContext(),"Display your message here",Toast.LENGTH_LONG).show();
		showToast(this,"onHandleWork");
		set_alarm(this);
		// TODO: Implement this method
	}

	@Override
	public void onDestroy()
	{
		showToast(this,"onDestroy");
		// TODO: Implement this method
		super.onDestroy();
	}

	@Override
	public void onCreate()
	{
		showToast(this,"onCreate");
		// TODO: Implement this method
		super.onCreate();
	}

	@Override
	public void onStart(Intent intent, int startId)
	{
		showToast(this,"onStart");
		// TODO: Implement this method
		super.onStart(intent, startId);
	}

	@Override
	public boolean onStopCurrentWork()
	{
		showToast(this,"onStopCurrentWork");
		// TODO: Implement this method
		return super.onStopCurrentWork();
	}
	

	

	/*@Override
	public void onStart(Intent intent, int startId)
	{
		Log.d(TAG, "onStart");
		
		// TODO: Implement this method
		super.onStart(intent, startId);
	}

	@Override
	public void onDestroy()
	{
		Log.d(TAG, "onDestroy");
		// TODO: Implement this method
		super.onDestroy();
	}*/

	
	
	ArrayList<ExampleItem>alarm_list=new ArrayList<>();
    private static final String TAG = "bootreceiver";
//	private  PowerManager.WakeLock wakeLock;
	
	
	
	
	public void set_alarm(Context context){
		loadAlarm(context);
        if(alarm_list.size()>0){
			int g = 0;
			while(g<alarm_list.size()){
				long time =Long.valueOf( alarm_list.get(g).getAlarm1());
				Calendar c = Calendar.getInstance();
				c.setTimeInMillis(time);
				c.add(Calendar.SECOND,-c.SECOND);
		//		Toast.makeText(context,"تتتتتت",Toast.LENGTH_LONG).show();
				intentt(context,c.getTimeInMillis(),g,c);
				g=g+1;
			}
		}
	}
	public void intentt(Context context,long time,int g,Calendar c){

		AlarmManager alarmManager = (AlarmManager)context.getSystemService(Context.ALARM_SERVICE);
		Intent i = new Intent(context,tou.bi.tools.blocnote.  MyReceiver.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);	
		int id = (int)time;
		//i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
		i.putExtra("title",alarm_list.get(g).getfilename());
		i.putExtra("id",alarm_list.get(g).getAlarm1());
		i.putExtra("path",alarm_list.get(g).getpath());
		//intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
		PendingIntent PI = PendingIntent.getBroadcast(context,id, i, 0);
		alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, c.getTimeInMillis(), PI);


	}
	public void loadAlarm(Context context){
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
	
	private void showToast(final Context mContext,final String string){
        if(mContext != null){
			Handler handler = new Handler(Looper.getMainLooper());
			handler.post(new Runnable() {
					@Override
					public void run() 
					{
						Toast.makeText(mContext, string, Toast.LENGTH_SHORT).show();
					}
				});

		}
	
	
	}}


	
	


