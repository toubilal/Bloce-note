package tou.bi.tools.blocnote;
import android.support.v7.widget.*;
import android.view.*;
import java.util.*;
import android.widget.*;
import android.graphics.drawable.*;
import android.graphics.*;
import android.icu.text.*;
import android.support.v4.content.*;
import android.content.res.*;

public class Nav_Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private ArrayList<String> mExampleList;
	private OnItemClickListener mListener;
	private int SelectPosition = 0;
    public interface OnItemClickListener {
        void onItemClick(int position);
		void onDelClick(int position);
    }
	
	public void setSelectposition(int Position){
		int g=SelectPosition;
		SelectPosition=Position;
		notifyItemChanged(g);
		notifyItemChanged(SelectPosition);
	}
	public int getSelectPosition(){
		
		return SelectPosition;
	}

    public void setOnItemClickListener(OnItemClickListener listener) {
        mListener = listener;
    }



	public  class ExampleViewHolder extends RecyclerView.ViewHolder {
		public ImageView mImageView;
        public TextView mTextView1;
        public ImageButton mDelimage;
		public ExampleViewHolder(View itemView,final OnItemClickListener listener) {
			super(itemView);
			mImageView = itemView.findViewById(R.id.nav_rowImageView);
            mTextView1 = itemView.findViewById(R.id.nav_rowTextView);
            mDelimage = itemView.findViewById(R.id.nav_rowImageButton);
			itemView.setOnClickListener(new View.OnClickListener() {					
					@Override
					public void onClick(View v) {
						if (listener != null) {
							int position = getAdapterPosition();
							notifyItemChanged(SelectPosition);
							SelectPosition=position;
							notifyItemChanged(SelectPosition);
							if (position != RecyclerView.NO_POSITION) {
								listener.onItemClick(position);
							}
						}
					}
				});
			mDelimage.setOnClickListener(new View.OnClickListener(){

					@Override
					public void onClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onDelClick(position);
							}
						}
						// TODO: Implement this method
					}
				});
			
		}
	}
	public  class ExampleViewHolder1 extends RecyclerView.ViewHolder{
		public ImageView mImageView;
        public TextView mTextView1;
        public ImageButton mDelimage;


		public ExampleViewHolder1(final View itemView1, final OnItemClickListener listener) {
            super(itemView1);
			mImageView = itemView.findViewById(R.id.nav_rowImageView);
            mTextView1 = itemView.findViewById(R.id.nav_rowTextView);
            mDelimage = itemView.findViewById(R.id.nav_rowImageButton);
			itemView.setOnClickListener(new View.OnClickListener() {					
					@Override
					public void onClick(View v) {
						if (listener != null) {
							int position = getAdapterPosition();
							notifyItemChanged(SelectPosition);
							SelectPosition=position;
							notifyItemChanged(SelectPosition);
							if (position != RecyclerView.NO_POSITION) {
								listener.onItemClick(position);
							}
						}
					}
				});
			mDelimage.setOnClickListener(new View.OnClickListener(){

					@Override
					public void onClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onDelClick(position);
							}
						}
						// TODO: Implement this method
					}
				});

		}
	}
	public Nav_Adapter(ArrayList<String> nav) {
		this.mExampleList = nav;
	}
	@Override
    public int getItemViewType(int position) {

        // Just as an example, return 0 or 2 depending on position
        // Note that unlike in ListView adapters, types don't have to be contiguous
		if(position==0||position==1){
			return  0;

		}else {
			return 1;}

		

    }
	
	
	@Override
	public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
		switch(viewType){
			case 0:View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.nav_row, parent, false);
				ExampleViewHolder evh = new ExampleViewHolder(v,mListener);
				return evh;
			case 1:View v1 = LayoutInflater.from(parent.getContext()).inflate(R.layout.nav_row, parent, false);
				ExampleViewHolder1 evh1 = new ExampleViewHolder1(v1,mListener);
				return evh1;
			default:
				return null;
		}
		
		
	}
	@Override
	public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
	
		switch(holder.getItemViewType()){
			
			case 0:
				final ExampleViewHolder viewHolder0 = (ExampleViewHolder)holder;
				int nightModeFlags =viewHolder0.itemView.getContext(). getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
				boolean isNightMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES;
				final int backgroundColor = isNightMode ? ContextCompat.getColor(viewHolder0.itemView.getContext(), R.color.colorBackground) : ContextCompat.getColor(viewHolder0.itemView.getContext(), R.color.colorBackground);
				int backgroundtext = isNightMode ? ContextCompat.getColor(viewHolder0.itemView.getContext(), R.color.colorText) : ContextCompat.getColor(viewHolder0.itemView.getContext(), R.color.colorText);
				int backgroundselect = isNightMode ? ContextCompat.getColor(viewHolder0.itemView.getContext(), R.color.colorControlHighlight) : ContextCompat.getColor(viewHolder0.itemView.getContext(), R.color.colorControlHighlight);
				viewHolder0.mTextView1.setText(mExampleList.get(viewHolder0.getAdapterPosition()));
				viewHolder0.mDelimage.setVisibility(View.INVISIBLE);
				if(position==0){
				viewHolder0.mImageView.setImageResource(R.drawable.ic_fd);}else if(position==1){
				viewHolder0.mImageView.setImageResource(R.drawable.ic_delete);}
				if(SelectPosition==holder.getAdapterPosition()){
					viewHolder0.mTextView1.setTextColor(Color.parseColor("#2196f3"));
					viewHolder0.mDelimage.setColorFilter(Color.parseColor("#2196f3"));
					viewHolder0.mImageView.setColorFilter(Color.parseColor("#2196f3"));
					viewHolder0.itemView.setBackgroundColor(backgroundselect);
				}else{
					viewHolder0.mTextView1.setTextColor(backgroundtext);
					viewHolder0.mDelimage.setColorFilter(Color.GRAY);
					viewHolder0.mImageView.setColorFilter(Color.GRAY);
					viewHolder0.itemView.setBackgroundColor(backgroundColor);
				}
				
				
				break;
			case 1:
				final ExampleViewHolder1 viewHolder1 = (ExampleViewHolder1)holder;
				int nightModeFlags1 =holder.itemView.getContext(). getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
				boolean isNightMode1 = nightModeFlags1 == Configuration.UI_MODE_NIGHT_YES;
				final int backgroundColor1 = isNightMode1 ? ContextCompat.getColor(viewHolder1.itemView.getContext(), R.color.colorBackground) : ContextCompat.getColor(viewHolder1 .itemView.getContext(), R.color.colorBackground);
				int backgroundtext1 = isNightMode1 ? ContextCompat.getColor(viewHolder1.itemView.getContext(), R.color.colorText) : ContextCompat.getColor(viewHolder1.itemView.getContext(), R.color.colorText);
				int backgroundselect1 = isNightMode1 ? ContextCompat.getColor(viewHolder1.itemView.getContext(), R.color.colorControlHighlight) : ContextCompat.getColor(viewHolder1.itemView.getContext(), R.color.colorControlHighlight);
				viewHolder1.mTextView1.setText(mExampleList.get(holder.getAdapterPosition()));
				viewHolder1.mImageView.setImageResource(R.drawable.ic_fd1);
				if(SelectPosition==holder.getAdapterPosition()){
					viewHolder1.mTextView1.setTextColor(Color.parseColor("#2196f3"));
					viewHolder1.mDelimage.setColorFilter(Color.parseColor("#2196f3"));
					viewHolder1.mImageView.setColorFilter(Color.parseColor("#2196f3"));
					viewHolder1.itemView.setBackgroundColor(backgroundselect1);
				}else{
					viewHolder1.mTextView1.setTextColor(backgroundtext1);
					viewHolder1.mDelimage.setColorFilter(Color.GRAY);
					viewHolder1.mImageView.setColorFilter(Color.GRAY);
					viewHolder1.itemView.setBackgroundColor(backgroundColor1);
				}
				break;
			
			
		}
		
		

		

	}
	@Override
	public int getItemCount() {
		return mExampleList.size();
	}
}
