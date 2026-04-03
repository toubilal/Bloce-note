package tou.bi.tools.blocnote;
import android.content.res.*;
import android.support.v7.app.*;
import android.os.*;
import android.support.v4.content.*;

public class BaseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
	/*int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
		boolean isNightMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES;
       	int backgroundColor = isNightMode ? ContextCompat.getColor(getApplicationContext(), R.color.colorPrimaryDark) : ContextCompat.getColor(getApplicationContext(), R.color.background_color);
		int backgroundtext = isNightMode ? ContextCompat.getColor(getApplicationContext(), R.color.colorPrimaryDark) : ContextCompat.getColor(getApplicationContext(), R.color.background_text);
		*/
		
		// Check if the user has enabled dark mode
        int nightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
	
		switch (nightMode) {
            case Configuration.UI_MODE_NIGHT_YES:
                // Set your app's theme to the dark mode style
                setTheme(R.style.AppTheme_Dark);
                break;
            case Configuration.UI_MODE_NIGHT_NO:
            case Configuration.UI_MODE_NIGHT_UNDEFINED:
            default:
                // Set your app's theme to the default style
                setTheme(R.style.AppTheme);
                break;
        }
		
		
		
		
    }
	
	
	
	
	
}

