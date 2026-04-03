package tou.bi.tools.blocnote;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import android.content.*;
import android.media.*;
import android.net.*;
import android.graphics.*;
import android.os.*;


public class NotificationHalper extends ContextWrapper {
    public static final String channelID = "channelID";
    public static final String channelName = "Channel Name";

    private NotificationManager mManager;

    public NotificationHalper(Context base) {
        super(base);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            createChannel();
        }
    }

    @TargetApi(Build.VERSION_CODES.O)
    private void createChannel() {
        NotificationChannel channel = new NotificationChannel(channelID, channelName, NotificationManager.IMPORTANCE_HIGH);
        getManager().createNotificationChannel(channel);
    }

    public NotificationManager getManager() {
        if (mManager == null) {
            mManager = (NotificationManager)  getSystemService(Context.NOTIFICATION_SERVICE);
        }

        return mManager;
    }

    public NotificationCompat.Builder getChannelNotification(String title,String message) {
		
		
		return new NotificationCompat.Builder(getApplicationContext(), channelID)
			.setContentTitle(title)
			.setContentText(message)
			.setSmallIcon(R.drawable.ic_launcher) 
		    .setVibrate(new long[] { 1000, 1000, 1000, 1000, 1000 })	
			.setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
			.setPriority(NotificationCompat.PRIORITY_DEFAULT)
			.setOngoing(false)
			.setLights(Color.RED, 3000, 3000)
			.setAutoCancel(true);
		
			}
}
