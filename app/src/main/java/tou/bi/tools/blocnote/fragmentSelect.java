package tou.bi.tools.blocnote;
import android.support.v4.app.*;
import android.view.*;
import android.os.*;
import android.widget.*;
import android.view.View.*;
import android.widget.ActionMenuView.*;

public class fragmentSelect extends Fragment
{
private LinearLayout mCoper,mCut,mShar,mDelete,mOption;
public OnClickListener listener;
public interface OnClickListener{
	void coper();void cut();
	void delete();void share();void option(int ID);
}
public void setClick(OnClickListener mlistener){
	listener=mlistener;
}
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
	{
		View v =inflater.inflate(R.layout.fragment_select,container,false);
		mCoper=v.findViewById(R.id.fragment_selectLinearLayoutCoper);
		mCut=v.findViewById(R.id.fragment_selectLinearLayoutCut);
		mDelete=v.findViewById(R.id.fragment_selectLinearLayoutDelete);
		mShar=v.findViewById(R.id.fragment_selectLinearLayoutShare);
		mOption=v.findViewById(R.id.fragment_selectLinearLayoutOption);
		mCoper.setOnClickListener(new  View. OnClickListener(){

				@Override
				public void onClick(View p1)
				{
					if(listener!=null){
						listener.coper();
					}
					// TODO: Implement this method
				}
			});
		mCut.setOnClickListener(new View.OnClickListener(){

				@Override
				public void onClick(View p1)
				{
					if(listener!=null){
						listener.cut();
					}
					// TODO: Implement this method
				}
			});
		mDelete.setOnClickListener(new View. OnClickListener(){

				@Override
				public void onClick(View p1)
				{
					if(listener!=null){
						listener.delete();
					}
					// TODO: Implement this method
				}
			});
		mShar.setOnClickListener(new View. OnClickListener(){

				@Override
				public void onClick(View p1)
				{
					if(listener!=null){
						listener.share();
					}
					// TODO: Implement this method
				}
			});
		mOption.setOnClickListener(new View. OnClickListener(){

				@Override
				public void onClick(View p1)
				{
					PopupMenu popupMenu = new PopupMenu(p1.getContext(), mOption);
					popupMenu.getMenu().add(Menu.NONE, 0, Menu.NONE,"Details");
					popupMenu.getMenu().add(Menu.NONE, 1, Menu.NONE,"Rename");
					popupMenu.getMenu().add(Menu.NONE, 2, Menu.NONE,"compress");
					popupMenu.getMenu().add(Menu.NONE, 3, Menu.NONE,"Add to home screen");
					
					popupMenu.setOnMenuItemClickListener(new PopupMenu. OnMenuItemClickListener(){

							@Override
							public boolean onMenuItemClick(MenuItem p1)
							{
								if(listener!=null){
								listener.option(p1.getItemId());
								}
								// TODO: Implement this method
								return true;
							}
						});
						popupMenu.show();
					// TODO: Implement this method
				}
			});
		
		
		
		// TODO: Implement this method
		return v;
	}
	
	
	
}
