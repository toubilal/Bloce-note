package tou.bi.tools.blocnote;

import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.os.Bundle;
import android.os.*;
import android.content.*;

public class Splashfirstactivity extends BaseActivity 
{
    
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.firstactivity);
		

       new Handler().postDelayed(new Runnable() {

				@Override
				public void run() {
					Intent i = new Intent(getApplicationContext(),MainActivity.class);
					startActivity(i);
					finish();
				}
			}, 1000);
        
        /*

To use AIDEUtils, create an instance of it in your activity and then you can use the functions defined in that class

for example, to create a simple toast using AIDEUtils, do this :

AIDEUtils utils = new AIDEUtils(getApplicationContext());
utils.toast("Simple Short Toast");

OR, you can use the following way :

private AIDEUtils utils;

*In onCreate*

utils = new AIDEUtils(getApplicationContext());
utils.toast("Simple Short Toast");

*/
        
    }
}
