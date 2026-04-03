package tou.bi.tools.blocnote;
import android.app.*;
import android.view.*;
import android.os.*;
import java.util.*;
import android.support.v7.widget.*;
import android.widget.AdapterView.*;
import android.support.v4.app.*;
import android.support.v4.app.Fragment;

public class fragmentPath extends Fragment
{
	String path;ArrayList<String> list;
	private RecyclerView mRecyclerView;private fragmentPathAdapter    mAdapter ;
	private fragment_Path listener;
	private static final String ARG_TEXT="STR";
	public interface fragment_Path {
        void onInputASent(String input,String folder);
    }
	public void setOnclick(fragment_Path mlistener){
		listener=mlistener;
	}
	
	public static fragmentPath newList(String text) {
        fragmentPath fragment = new fragmentPath();
        Bundle args = new Bundle();
		args.putString(ARG_TEXT, text);
        fragment.setArguments(args);
        return fragment;
    }

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
	{
		View v =inflater.inflate(R.layout.fragment_path,container,false);
		 list=new ArrayList<String>();
		mRecyclerView = v.findViewById(R.id.recyclerView_FragmentPath);
		 
		 
		if (getArguments() != null) {
            path = getArguments().getString(ARG_TEXT);
			list.add(path);
			/*String[] lisString=path.split("/");
			for(int i=1;i<lisString.length;i++){
				list.add(lisString[i]);
			}*/
			mRecyclerView.setHasFixedSize(true);
			LinearLayoutManager    mLayoutManager = new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false);
			    mAdapter = new fragmentPathAdapter(list);
			mRecyclerView.setLayoutManager(mLayoutManager);
			mRecyclerView.setAdapter(mAdapter);
			mAdapter.setOnItemClickListener(new fragmentPathAdapter.OnItemClickListener(){

					@Override
					public void onItemClick(int position)
					{
						if (!mAdapter.getOpen()){
							String[] lisString=list.get(0).split("/");
							list.clear();
							for(int i=1;i<lisString.length;i++){
							 list.add(lisString[i]);
							 }
							 mAdapter.setOpen(true);
							 mAdapter.notifyDataSetChanged();
							mRecyclerView.scrollToPosition(list.size()-1);
							startTask();
							}else{
								
								if(list.size()>position+1){
									String folder="";
									 folder=list.get(position+1);
									for(int i =list.size()-1;i>position;i--){
										list.remove(i);
									}
									//notifyItemRangeRemoved(position+1,mExampleList.size()-1);
								
						String input = "/";
						for(int i=0;i<list.size();i++){
							if(i==list.size()-1){input=input+list.get(i);}else{
							input=input+list.get(i)+"/";
						}
						}
						if(listener!=null){
							listener.onInputASent(input,folder);
						}
						mAdapter.notifyDataSetChanged();
						mRecyclerView.scrollToPosition(position);
						}
						startTask();
						// TODO: Implement this method
					}}
				});
		
			mRecyclerView.setOnTouchListener(new OnTouchListener(){

					@Override
					public boolean onTouch(View p1, MotionEvent p2)
					{
						startTask();
						// TODO: Implement this method
						return false;
					}
				});
			
        }
		
	
		
		
		
		// TODO: Implement this method
		return v;
	}
	private Handler handler1 = new Handler();
	private Runnable task;

// Call this method when you want to start the task
	public void startTask() {
		// Cancel any previously requested tasks
		handler1.removeCallbacks(task);

		// Create the task
		task = new Runnable() {
			@Override
			public void run() {
				String input="/";
				for(int i=0;i<list.size();i++){
					if(i==list.size()-1){input=input+list.get(i);}else{
						input=input+list.get(i)+"/";
					}
				}
				list.clear();mAdapter.setOpen(false);
				list.add(input);mAdapter.notifyDataSetChanged();
				RecyclerView.SmoothScroller smoothScroller = new LinearSmoothScroller(getContext()) {
					@Override protected int getVerticalSnapPreference() {
						return LinearSmoothScroller.SNAP_TO_START;
					}
				};smoothScroller.setTargetPosition(0);
				mRecyclerView.getLayoutManager().startSmoothScroll(smoothScroller);
				// Do your work here
			}
		};

		// Schedule the task to run two seconds later
		handler1.postDelayed(task, 5000);
	}

	@Override
	public void onDetach()
	{
		// TODO: Implement this method
		super.onDetach();
	}
	public void setTextpath(String path){
	if(mAdapter.getOpen()){
		String[] lisString=path.split("/");
		list.clear();
		for(int i=1;i<lisString.length;i++){
			list.add(lisString[i]);
		}
		mAdapter.setOpen(true);
		mAdapter.notifyDataSetChanged();
		RecyclerView.SmoothScroller smoothScroller = new LinearSmoothScroller(getContext()) {
			@Override protected int getVerticalSnapPreference() {
				return LinearSmoothScroller.SNAP_TO_START;
			}
		};smoothScroller.setTargetPosition(0);
		mRecyclerView.getLayoutManager().startSmoothScroll(smoothScroller);
		
		
	}else{
		list.clear();list.add(path);
		mAdapter.notifyDataSetChanged();
		RecyclerView.SmoothScroller smoothScroller = new LinearSmoothScroller(getContext()) {
			@Override protected int getVerticalSnapPreference() {
				return LinearSmoothScroller.SNAP_TO_START;
			}
		};smoothScroller.setTargetPosition(0);
		mRecyclerView.getLayoutManager().startSmoothScroll(smoothScroller);
		
	}}
	

	
	
}
