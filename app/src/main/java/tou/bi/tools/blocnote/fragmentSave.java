package tou.bi.tools.blocnote;
import android.support.v4.app.Fragment;
import android.os.*;
import android.view.*;
import android.widget.*;
import android.view.View.*;
import android.text.*;

public class fragmentSave extends Fragment
{
	EditText mEdittext;Button mbutton;

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
	{View v =inflater.inflate(R.layout.fragment_save,container,false);
	mEdittext=v.findViewById(R.id.t3);mbutton=v.findViewById(R.id.mb2);
		mEdittext.setOnFocusChangeListener(new OnFocusChangeListener(){

				@Override
				public void onFocusChange(View p1, boolean p2)
				{
					if(p2){
						if(mEdittext.getText().toString().lastIndexOf(".")!=-1){
							mEdittext.setSelection(0,mEdittext.getText().toString().lastIndexOf("."));}
					}
					// TODO: Implement this method
				}
			});

		




	// TODO: Implement this method
		return v;
	}

	
	
	
	
	
	
	
}
