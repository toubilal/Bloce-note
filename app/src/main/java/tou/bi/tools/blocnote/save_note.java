package tou.bi.tools.blocnote;
import android.os.*;
import java.io.*;
import android.widget.*;
import android.support.v4.content.*;
import android.content.pm.*;
import android.content.*;
import android.app.*;
import android.support.v4.app.*;
import android.*;

public class save_note
{
	public void saveas(Context context, String p1,String p2,boolean p3,String toJson) {
		
		
		String state = Environment.getExternalStorageState();
		if (Environment.MEDIA_MOUNTED.equals(state)) {
			if (Build.VERSION.SDK_INT >= 23) {
				if (checkPermission(context)) {

					File dir = new File(p1);
					dir.mkdir();
					File file = new File(dir,"/"+ p2);
					if(p3==true){
                        FileOutputStream os = null;
						try {
							os = new FileOutputStream(file);
							os.write(toJson.getBytes());
							os.close();
							

                        } catch (IOException e) {
							e.printStackTrace();
                        }}else{				
						file.mkdir();
					}
				} else {

		//			Toast.makeText(this,"Request permission",Toast.LENGTH_LONG).show();
					// Code for permission
				}
			} else {

				File dir = new File(p1);
				dir.mkdir();
				File file = new File(dir,"/"+ p2);
				if(p3==true){
					FileOutputStream os = null;
					try {
                        os = new FileOutputStream(file);
                        os.write(toJson.getBytes());
                        os.close();
					} catch (IOException e) {
                        e.printStackTrace();
					}}else{
					file.mkdir();
				}
			}
		}


	}
	private boolean checkPermission(Context context) {
		int result = ContextCompat.checkSelfPermission(context, android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
		if (result == PackageManager.PERMISSION_GRANTED) {
			return true;
		} else {
			return false;
		}
	}
	
	
}
