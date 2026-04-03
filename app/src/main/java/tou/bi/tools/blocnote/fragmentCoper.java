package tou.bi.tools.blocnote;
import android.support.v4.app.Fragment;
import android.os.*;
import android.view.*;
import android.widget.*;
import android.view.View.*;

public class fragmentCoper extends Fragment
{
	private boolean cut;private Button mBarButton1,mBarButton2;
	private int path;private TextView mText;private ImageView mImage;
	private static final  String ARG_PATH="PATH";
	private static final  String ARG_CUT="CUT";
	private onclickBarButton listener;
	public void setOnclick(onclickBarButton mlistener){
		listener=mlistener;
	}
	
	public interface onclickBarButton{
		void onclickBarButton1();
		void onclickBarButton2();
	}
	public static fragmentCoper newPath(Integer path,boolean cut) {
        fragmentCoper fragment = new fragmentCoper();
        Bundle args = new Bundle();
		args.putInt(ARG_PATH, path);
		args.putBoolean(ARG_CUT,cut);
        fragment.setArguments(args);
        return fragment;
    }

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
	{
		View v =inflater.inflate(R.layout.fragment_coper,container,false);
		
		if (getArguments() != null) {
            path = getArguments().getInt(ARG_PATH);
			cut =getArguments().getBoolean(ARG_CUT);
			}
			mBarButton1=v.findViewById(R.id.fragment_coperButton1);
		    mBarButton2=v.findViewById(R.id.fragment_coperButton2);
			if(cut){
				mBarButton2.setText("Move here");
			}else{
				mBarButton2.setText("Coper here");
			}
		mText =v.findViewById(R.id.fragment_coperTextView);
		mImage=v.findViewById(R.id.fragment_coperImageView);
		if(path==1){
			mText.setText(String.valueOf(path)+"  item");
		}else{
			mText.setText(String.valueOf(path)+"  items");
		}
		mBarButton1.setOnClickListener(new OnClickListener(){

				@Override
				public void onClick(View p1)
				{
					if(listener!=null){
						listener.onclickBarButton1();
					}
					// TODO: Implement this method
				}
			});
		mBarButton2.setOnClickListener(new OnClickListener(){

				@Override
				public void onClick(View p1)
				{
					if(listener!=null){
						listener.onclickBarButton2();
					}
					// TODO: Implement this method
				}
			});
		// TODO: Implement this method
		return v;
	}
	
	
	
	
}
