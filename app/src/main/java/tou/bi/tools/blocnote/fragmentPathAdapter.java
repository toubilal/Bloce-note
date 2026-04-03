package tou.bi.tools.blocnote;
import android.support.v7.widget.*;
import android.view.*;
import android.annotation.*;
import java.util.*;
import android.support.v4.app.*;
import android.widget.*;
import android.widget.AdapterView.*;
import android.icu.text.*;
import android.graphics.*;
import android.content.res.*;
import android.support.v4.content.*;

public class fragmentPathAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private ArrayList<String> mExampleList;
	private OnItemClickListener mListener;
	private boolean open=false;
	DecimalFormat df = new DecimalFormat("0.00");
	private OnItemLongClickListener mLongListener;
	private boolean click=true;
	public interface OnItemLongClickListener{
		void OnItemLongClickListener(int positoin);
	}
	public boolean getOpen(){
		return open;
	}
	public void setOpen(boolean open){
		this.open=open;
	}
	public interface OnItemClickListener {
        void onItemClick(int position);
		
    }
	
	public void setOnItemClickListener(OnItemClickListener listener) {
        mListener = listener;
    }
	public void setclick(boolean p1){
		click=p1;
	}
	public void setOnItlemLongClickListener(OnItemLongClickListener listener1){
		mLongListener =listener1;
	}
	
	public  class fragmentPathAdapter extends RecyclerView.ViewHolder {
		public ImageView mImageView;
		public TextView mTextView1;
		
		public fragmentPathAdapter(final View itemView,final OnItemClickListener listener) {
			super(itemView);
			itemView.setOnLongClickListener(new View.OnLongClickListener(){

					@Override
					public boolean onLongClick(View p1)
					{
						if (mLongListener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION&&click) {
								mLongListener.OnItemLongClickListener(position);

							}
						}
						// TODO: Implement this method
						return true;
					}
				});
			itemView.setOnClickListener(new View.OnClickListener() {					
					@Override
					public void onClick(View v) {
						if (listener != null ) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION&&click) {
									listener.onItemClick(position);
							}
						}
					}
				});
			mTextView1 = itemView.findViewById(R.id.rowlistfragmentTextView);
			//mTextView2 = itemView.findViewById(R.id.list_home_rowTextView2);

		}
	}
	public fragmentPathAdapter(ArrayList<String> aa) {
		mExampleList = aa;
	}
	@Override
    public int getItemViewType(int position) {
		return 0;
	}

	@Override
	public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
		switch(viewType){
			case 0 :return  new fragmentPathAdapter(LayoutInflater.from(parent.getContext()).inflate(R.layout.rowlistfragment, parent, false),mListener);
			}return null;
	}
	@Override
	public void onBindViewHolder(final RecyclerView.ViewHolder holde, final int position)  {
		//////////////////////////////
		//////////////////////////////
        switch(holde.getItemViewType()){
			case 0:
				final fragmentPathAdapter holder = (fragmentPathAdapter)holde;
				int nightModeFlags =holder.itemView.getContext(). getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
				boolean isNightMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES;
				final int backgroundColor = isNightMode ? ContextCompat.getColor(holder.itemView.getContext(), R.color.colorBackground) : ContextCompat.getColor(holder.itemView.getContext(), R.color.colorBackground);
				int backgroundtext = isNightMode ? ContextCompat.getColor(holder.itemView.getContext(), R.color.colorText) : ContextCompat.getColor(holder.itemView.getContext(), R.color.colorText);
				
				
				if(!open){
					holder.mTextView1.setText(mExampleList.get(position));
					holder.mTextView1.setTextColor(backgroundtext);
				}else{
				holder.mTextView1.setText(mExampleList.get(position)+"    >");
				if(position==mExampleList.size()-1){
					holder.mTextView1.setTextColor(Color.BLUE);
					holder.mTextView1
					.setTypeface(null, Typeface.BOLD);
				}else{
					holder.mTextView1.setTextColor(backgroundtext);
					holder.mTextView1
						.setTypeface(null, Typeface.NORMAL);
				}}
				break;		}}
	@Override
	public int getItemCount() {
		return mExampleList.size();
	}



	





}

