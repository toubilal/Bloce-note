package tou.bi.tools.blocnote;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import android.widget.*;
import tou.bi.tools.blocnote.exampleadapter.*;
import android.view.*;
import java.io.*;
import java.sql.*;
import android.content.*;
import com.google.gson.*;
import android.view.View.*;
import android.icu.text.*;
import android.graphics.*;
import android.widget.PopupMenu.*;
import java.nio.channels.*;
import android.support.v7.app.*;
import android.text.*;


public  class exampleadapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private ArrayList<ExampleItem> mExampleList;
	private ArrayList<String> nav=new ArrayList<>();
	private OnItemClickListener mListener;
	private ArrayList<ExampleItem> aa;
    private String FolderPosition="Mes notes";
	private int selectPosition=0;
	public interface OnItemClickListener {
        void onItemClick(int position);
		void onNotifyClick(int position);
		void onNotifyLongClick(int position);
    }
	

    public void setOnItemClickListener(OnItemClickListener listener) {
        mListener = listener;
    }
	
	    public  class ExampleViewHolder extends RecyclerView.ViewHolder {
        public ImageView mImageView;
        public TextView mTextView1;
        public TextView mTextView2;
		public ImageView mImageNotify;
		
        public ImageButton buttonViewOption;

        public ExampleViewHolder(final View itemView, final OnItemClickListener listener) {
            super(itemView);
            mImageView = itemView.findViewById(R.id.list_rowImageView1);
            mTextView1 = itemView.findViewById(R.id.list_rowTextView1);
            mTextView2 = itemView.findViewById(R.id.list_rowTextView2);
			mImageNotify=itemView.findViewById(R.id.row_notify);
			
			buttonViewOption = itemView.findViewById(R.id.list_rowImageButton);
            itemView.setOnClickListener(new View.OnClickListener() {					
				@Override
					public void onClick(View v) {
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onItemClick(position);
							}
						}
					}
				});
			mImageNotify.setOnClickListener(new View.OnClickListener(){

					@Override
					public void onClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onNotifyClick(position);
							}
						}
						// TODO: Implement this method
					}
				});
			mImageNotify.setOnLongClickListener(new View.OnLongClickListener(){

					@Override
					public boolean onLongClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onNotifyLongClick(position);
							}
						}
						// TODO: Implement this method
						return false;
					}
				});
        }
    }
	public  class ExampleViewHolder1 extends RecyclerView.ViewHolder{
		public TextView mTextViewrow2;
		public View mViewrow2;
		
		
		public ExampleViewHolder1(final View itemView1, final OnItemClickListener listener) {
            super(itemView1);
			mTextViewrow2=itemView1.findViewById(R.id.list_rowTextView3);
			mViewrow2=itemView1.findViewById(R.id.list_rowView2);
			itemView1.setEnabled(false);
		
	}
	}
	public  class ExampleViewHolder2 extends RecyclerView.ViewHolder{
		public ImageView mImageViewrow1;
		public ImageButton pin_buttonrow1;
        public TextView mTextView1row1;
        public TextView mTextView2row1;
		public ImageView mImageNotify;


		public ExampleViewHolder2(final View itemView2, final OnItemClickListener listener) {
            super(itemView2);
			mImageNotify=itemView2.findViewById(R.id.row_notify1);
			mImageViewrow1=itemView2.findViewById(R.id.list_row1ImageView1);
			pin_buttonrow1=itemView2.findViewById(R.id.list_row1ImageButton1);
			mTextView1row1=itemView2.findViewById(R.id.list_row1TextView1);
				mTextView2row1=itemView2.findViewById(R.id.list_row1TextView2);
			itemView2.setOnClickListener(new View.OnClickListener() {					
					@Override
					public void onClick(View v) {
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onItemClick(position);
							}
						}
					}
				});
			mImageNotify.setOnClickListener(new View.OnClickListener(){

					@Override
					public void onClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onNotifyClick(position);
							}
						}
						// TODO: Implement this method
					}
				});
			mImageNotify.setOnLongClickListener(new View.OnLongClickListener(){

					@Override
					public boolean onLongClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onNotifyLongClick(position);
							}
						}
						// TODO: Implement this method
						return false;
					}
				});

		}
	}
	public  class ExampleViewHolder3 extends RecyclerView.ViewHolder{
		public ImageView mImageViewrow1;
		public ImageView mImageNotify;
		public ImageButton pin_buttonrow1;
        public TextView mTextView1row1;
        public TextView mTextView2row1;



		public ExampleViewHolder3(final View itemView2, final OnItemClickListener listener) {
            super(itemView2);
			mImageNotify=itemView2.findViewById(R.id.row_notify);
			mImageViewrow1=itemView2.findViewById(R.id.list_rowImageView1);
			pin_buttonrow1=itemView2.findViewById(R.id.list_rowImageButton);
			mTextView1row1=itemView2.findViewById(R.id.list_rowTextView1);
			mTextView2row1=itemView2.findViewById(R.id.list_rowTextView2);
			itemView2.setOnClickListener(new View.OnClickListener() {					
					@Override
					public void onClick(View v) {
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onItemClick(position);
							}
						}
					}
				});
				
			/*mImageNotify.setOnClickListener(new View.OnClickListener(){

					@Override
					public void onClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onNotifyClick(position);
							}
						}
						// TODO: Implement this method
					}
				});*/

		}
	}
	public  class ExampleViewHolder4 extends RecyclerView.ViewHolder{
		public TextView mTextViewrow2;
		public TextView mTextViewrow1;


		public ExampleViewHolder4(final View itemView1, final OnItemClickListener listener) {
            super(itemView1);
			mTextViewrow2=itemView1.findViewById(R.id.list_row3TextView);
			mTextViewrow1=itemView1.findViewById(R.id.list_row3TextView1);
			itemView1.setEnabled(false);

		}
		}
	public  class ExampleViewHolder5 extends RecyclerView.ViewHolder{
		public ImageView mImageViewrow1;
		public ImageButton pin_buttonrow1;
        public TextView mTextView1row1;
        public TextView mTextView2row1;
		public ImageView mImageNotify;



		public ExampleViewHolder5(final View itemView2, final OnItemClickListener listener) {
            super(itemView2);
			mImageNotify=itemView2.findViewById(R.id.row_notify1);
			mImageViewrow1=itemView2.findViewById(R.id.list_row1ImageView1);
			pin_buttonrow1=itemView2.findViewById(R.id.list_row1ImageButton1);
			mTextView1row1=itemView2.findViewById(R.id.list_row1TextView1);
			mTextView2row1=itemView2.findViewById(R.id.list_row1TextView2);
			mImageViewrow1=itemView2.findViewById(R.id.list_rowImageButton1);
			itemView2.setOnClickListener(new View.OnClickListener() {					
					@Override
					public void onClick(View v) {
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onItemClick(position);
							}
						}
					}
				});
			mImageNotify.setOnClickListener(new View.OnClickListener(){

					@Override
					public void onClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onNotifyClick(position);
							}
						}
						// TODO: Implement this method
					}
				});
			mImageNotify.setOnLongClickListener(new View.OnLongClickListener(){

					@Override
					public boolean onLongClick(View p1)
					{
						if (listener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION) {
								listener.onNotifyLongClick(position);
							}
						}
						// TODO: Implement this method
						return false;
					}
				});

		}
	}
		
		
		
	@Override
    public int getItemViewType(int position) {
		
        // Just as an example, return 0 or 2 depending on position
        // Note that unlike in ListView adapters, types don't have to be contiguous
		if(mExampleList.get(position).getText3().toString().equals("pp")){
			return  2;
			
		}else if(mExampleList.get(position).getText3().equals("pin")){
			return 3;}
			else if(mExampleList.get(position).getText3().equals("bin")){
				return 4;
			}else if(mExampleList.get(position).getText3().equals("bb")){
				return 5;}
		else if(mExampleList.get(position).getText3().equals("pin1")){
			return 6;
		}
		else{
			return 0;
		}
		
    }
	public void setNav(ArrayList<String> nav1,int p){
		nav.clear();
		FolderPosition = nav1.get(p);
		nav.addAll(nav1);
		if(p==0){
			nav.remove(1);nav.remove(0);
		}else if(p==1){nav.remove(1);}else{
		nav.remove(p);nav.remove(1);
		}
		selectPosition=p;
	}
	public exampleadapter(ArrayList<ExampleItem> mExampleList) {
        this.mExampleList = mExampleList;
		
    }
	
	
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
		switch(viewType){
			case 0:  return new ExampleViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_row, parent, false),mListener); 
			
			case 2:  return new ExampleViewHolder1(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_row2, parent, false),mListener);
				
			case 3:  return new ExampleViewHolder2(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_row1, parent, false),mListener);
			case 4: return new ExampleViewHolder3(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_row, parent, false),mListener);
			case 5: return new ExampleViewHolder4(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_row3, parent, false),mListener);
			case 6:return new ExampleViewHolder5(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_row1, parent, false),mListener);
			default:
			return null;
			}
	
		
	}
	   @Override
	   public void onBindViewHolder(final RecyclerView.ViewHolder holder, final int position) {
      //  final ExampleItem currentItem = mExampleList.get(position);
		   switch (holder.getItemViewType()) {
			   case 0:
				   final ExampleViewHolder viewHolder0 = (ExampleViewHolder)holder;
				   if(mExampleList.get(viewHolder0.getAdapterPosition()).getAlarm()){
				   viewHolder0.mImageNotify.setColorFilter(Color.parseColor("#2196f3"));}
				   else{
					   viewHolder0.mImageNotify.setColorFilter(Color.LTGRAY);
				   }
				   viewHolder0.buttonViewOption.setOnClickListener(new View.OnClickListener() {
						   @Override
						   public void onClick(final View view) {

							   //creating a popup menu
							   PopupMenu popup = new PopupMenu(view.getContext(), viewHolder0.buttonViewOption);
							   //inflating menu from xml resource
							   popup.inflate(R.menu.option_3);
							   popup.getMenu().add(Menu.NONE, 1, Menu.NONE, "Rename");
							   final SubMenu  menupopup=  popup.getMenu().addSubMenu(Menu.NONE, 0, Menu.NONE,"Move to");
							    int i = 2;
								final ArrayList<Integer> s =new ArrayList<>();
							   while (i <= nav.size()+1) {
								   menupopup.add(Menu.NONE, i, Menu.NONE, nav.get(i-2));
								   s.add(i);
								   i++;
							   }
							   if(nav.size()==0){
								   menupopup.getItem().setEnabled(false);
							   }
							   
							   //adding click listener
							   popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {

									   @Override
									   public boolean onMenuItemClick(MenuItem p1)
									   {
										  int k=p1.getItemId();
										   for(int i=0 ; i<s.size();i++){
											   if(k==s.get(i)){
												   
													   MoveTo(viewHolder0.getAdapterPosition(),view.getContext(),mExampleList.get(viewHolder0.getAdapterPosition()).getpath() + mExampleList.get(viewHolder0.getAdapterPosition()).getfilename(), view.getContext().getFilesDir().toString() + "/" + nav.get(i) + "/" + mExampleList.get(viewHolder0.getAdapterPosition()).getfilename(),false);
												        refrech(position);
												   
												   
											   }
										   }
										   
										   switch (p1.getItemId()) {
											   case R.id.item1:
												   epingle(viewHolder0.getAdapterPosition());
												   saveData(view.getContext());
												   if(mExampleList.get(mExampleList.size()-1).getText3().equals("pp")){
													   mExampleList.remove(mExampleList.size()-1);
													   notifyItemRemoved(mExampleList.size()-1);
												   }
												   //handle menu1 click
												   break;
											   case R.id.item2:
												   int p=viewHolder0.getAdapterPosition();
												  Delete(p,view.getContext());
												  
												   refrech(p);
												//handle menu2 click
												   break;
											   case 1:
												   alertReName(view.getContext(),viewHolder0.getAdapterPosition());
												   
												   break;
											   
												   // Delete(p2);
												 //  refrech(holder.getAdapterPosition());
												   //handle menu3 click
												   
												   
											   default:
												   return false;

										   }
										   // TODO: Implement this method

										   return false;
									   }


								   });
							   //displaying the popup
							   popup.show();  
						   }
					   });

				   //   holder.mImageView.setImageResource(currentItem.getImageResource());
				   viewHolder0.mTextView1.setText(mExampleList.get(holder.getAdapterPosition()).getfilename());
				   if(!mExampleList.get(holder.getAdapterPosition()).getText3().equals("pp")&&!mExampleList.get(position).getText3().equals("pin")){
					   viewHolder0.mTextView2.setText(mExampleList.get(holder.getAdapterPosition()).getText4());
				   }
				   //holder.mTextView2.setText(currentItem.getpath());
				   
				   break;

			   case 2:
				   ExampleViewHolder1 viewHolder2 = (ExampleViewHolder1)holder;
				   viewHolder2.mTextViewrow2.setText(mExampleList.get(holder.getAdapterPosition()).getpath());
				   
				   break;
			   case 3:  
				   final ExampleViewHolder2 viewHolder3 = (ExampleViewHolder2)holder;   
				   viewHolder3.mTextView1row1.setText(mExampleList.get(holder.getAdapterPosition()).getfilename());
				   viewHolder3.mTextView2row1.setText(mExampleList.get(holder.getAdapterPosition()).getText4());   
				   if(mExampleList.get(viewHolder3.getAdapterPosition()).getAlarm()){
					   viewHolder3.mImageNotify.setColorFilter(Color.parseColor("#2196f3"));}
				   else{
					   viewHolder3.mImageNotify.setColorFilter(Color.LTGRAY);
				   }
				   viewHolder3.pin_buttonrow1.setOnClickListener(new View.OnClickListener(){

						   @Override
						   public void onClick(final View view)
						   {
							   PopupMenu popup=new PopupMenu( view.getContext(),viewHolder3.pin_buttonrow1 );
							   popup.inflate(R.menu.option_4);
							   popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener(){

									   @Override
									   public boolean onMenuItemClick(MenuItem p1)
									   {
										   
										   
										   switch (p1.getItemId()){
										   case R.id.item1 :
												   unPin(mExampleList.get(viewHolder3.getAdapterPosition()).getpath()+mExampleList.get(viewHolder3.getAdapterPosition()).getfilename());
												   saveData(view.getContext());
											   break;
										   case R.id.item2 :
											   
											   DeletePin(viewHolder3.getAdapterPosition(),view.getContext());
											   
											   break;
										   
											 /*  default:
											   Toast.makeText(viewHolder3.pin_buttonrow1.getContext(),"",Toast.LENGTH_LONG).show();
												   break;*/
										   }
										   
										   // TODO: Implement this method
										   return true;
									   }
								   });
							   popup.show();
							   
							   // TODO: Implement this method
						   }
					   });
				   break;
				   case 4 :
				   final ExampleViewHolder3 viewHolder4 = (ExampleViewHolder3)holder;
				   viewHolder4.mTextView1row1.setText(mExampleList.get(holder.getAdapterPosition()).getfilename());
				   viewHolder4.mImageNotify.setVisibility(View.INVISIBLE);
				   /* if(mExampleList.get(viewHolder4.getAdapterPosition()).getAlarm()){
					   viewHolder4.mImageNotify.setColorFilter(Color.parseColor("#2196f3"));}
				   else{
					   viewHolder4.mImageNotify.setColorFilter(Color.LTGRAY);
				   }*/
				   viewHolder4.mTextView2row1.setText(mExampleList.get(holder.getAdapterPosition()).getText4());
				   viewHolder4.pin_buttonrow1.setOnClickListener(new View.OnClickListener(){

						   @Override
						   public void onClick(final View view)
						   {
							   PopupMenu popup=new PopupMenu(view.getContext(),viewHolder4.pin_buttonrow1);
							   
							   SubMenu sub = popup.getMenu().addSubMenu(Menu.NONE, 1, Menu.NONE,"Restore to");
							   int i = 2;
							   final ArrayList<Integer> s =new ArrayList<>();
							   while (i <= nav.size()+1) {
								   sub.add(Menu.NONE, i, Menu.NONE, nav.get(i-2));
								   s.add(i);
								   i++; }
								  
							   popup.getMenu().add(Menu.NONE, 0, Menu.NONE,"Delete");
							   popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {

									   @Override
									   public boolean onMenuItemClick(MenuItem p1)
									   {
										   int k=p1.getItemId();
										   
										   for(int i=0 ; i<s.size();i++){
											   if(k==s.get(i)){

												   RestoreTo(mExampleList.get(viewHolder4.getAdapterPosition()).getpath()+mExampleList.get(viewHolder4.getAdapterPosition()).getfilename(),view.getContext().getFilesDir()+"/"+nav.get(i)+"/",mExampleList.get(viewHolder4.getAdapterPosition()).getfilename());
												   mExampleList.remove(viewHolder4.getAdapterPosition());
												   notifyItemRemoved(viewHolder4.getAdapterPosition());


											   }
										   }
										   if(k==0){
											   File f = new File(mExampleList.get(viewHolder4.getAdapterPosition()).getpath()+mExampleList.get(viewHolder4.getAdapterPosition()).getfilename());   
											   if(f.exists()){
												   f.delete();
												   mExampleList.remove(viewHolder4.getAdapterPosition());notifyItemRemoved(viewHolder4.getAdapterPosition());
											   }else{
												   mExampleList.remove(viewHolder4.getAdapterPosition());notifyItemRemoved(viewHolder4.getAdapterPosition());
											   }
											   }
										   
										   
										   
										   // TODO: Implement this method
										   return false;
									   }
								   });
							   // TODO: Implement this method
							   popup.show();
						   }
					   });
				  
				   
				   break;
			   case 5 :
				   ExampleViewHolder4 viewHolder5 = (ExampleViewHolder4)holder;
				   
				   viewHolder5.mTextViewrow2.setText(mExampleList.get(viewHolder5.getAdapterPosition()).getpath());
				   viewHolder5.mTextViewrow1.setText(mExampleList.get(viewHolder5.getAdapterPosition()).getfilename());
				 break;
				 case 6:
				   final ExampleViewHolder5 viewHolder6 = (ExampleViewHolder5)holder;   
				   viewHolder6.mImageViewrow1.setVisibility(View.VISIBLE);
				   viewHolder6.mTextView1row1.setText(mExampleList.get(holder.getAdapterPosition()).getfilename());
				   if(mExampleList.get(viewHolder6.getAdapterPosition()).getAlarm()){
					   viewHolder6.mImageNotify.setColorFilter(Color.parseColor("#2196f3"));}
				   else{
					   viewHolder6.mImageNotify.setColorFilter(Color.LTGRAY);
				   }
				   viewHolder6.mTextView2row1.setText(mExampleList.get(holder.getAdapterPosition()).getText4());   
				   viewHolder6.pin_buttonrow1.setOnClickListener(new View.OnClickListener(){

						   @Override
						   public void onClick(final View view)
						   {
							   PopupMenu popup=new PopupMenu( view.getContext(),viewHolder6.pin_buttonrow1 );
							   popup.inflate(R.menu.option_4);
							   popup.getMenu().add(Menu.NONE, 0, Menu.NONE, "Rename");
							   SubMenu sub = popup.getMenu().addSubMenu(Menu.NONE, 1, Menu.NONE,"Move to");
							   int i = 2;
							   final ArrayList<Integer> s =new ArrayList<>();
							   while (i <= nav.size()+1) {
								   sub.add(Menu.NONE, i, Menu.NONE, nav.get(i-2));
								   s.add(i);
								   i++; }
							   if(nav.size()==0){
								   sub.getItem().setEnabled(false);
							   }
							   popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener(){

									   @Override
									   public boolean onMenuItemClick(MenuItem p1)
									   {

										   int k=p1.getItemId();

										   for(int i=0 ; i<s.size();i++){
											   if(k==s.get(i)){
												   MoveTo(viewHolder6.getAdapterPosition(),view.getContext(),mExampleList.get(viewHolder6.getAdapterPosition()).getpath() + mExampleList.get(viewHolder6.getAdapterPosition()).getfilename(), view.getContext().getFilesDir().toString() + "/" + nav.get(i) + "/" + mExampleList.get(viewHolder6.getAdapterPosition()).getfilename(),false);
												     refrech(viewHolder6.getAdapterPosition());
											   }
										   }
										   switch (p1.getItemId()){
											   case R.id.item1 :
												   unPin(mExampleList.get(viewHolder6.getAdapterPosition()).getpath()+mExampleList.get(viewHolder6.getAdapterPosition()).getfilename());
												   saveData(view.getContext());
												   break;
											   case R.id.item2 :
												   DeletePin(viewHolder6.getAdapterPosition(),view.getContext());
												   saveData(view.getContext());
												   break;
											   case 0:
												   alertReName(view.getContext(),viewHolder6.getAdapterPosition());
												   break;
												   /*  default:
													Toast.makeText(viewHolder3.pin_buttonrow1.getContext(),"",Toast.LENGTH_LONG).show();
													break;*/
										   }

										   // TODO: Implement this method
										   return true;
									   }
								   });
							   popup.show();

							   // TODO: Implement this method
						   }
					   });
				 
				 }
	  
	  
		
    }

    @Override
    public int getItemCount() {
        return mExampleList.size();
    }
	private void epingle(int position){
		final ExampleItem currentItem = mExampleList.get(position);
		if(!mExampleList.get(0).getpath().equals("Pinned")){
			mExampleList.set(position, new ExampleItem(mExampleList.get(position).getpath(),mExampleList.get(position).getfilename(),"pin1",mExampleList.get(position).getText4(),mExampleList.get(position).getAlarm(),mExampleList.get(position).getAlarm1()));
		    notifyItemChanged(position);
			mExampleList.add(0,new ExampleItem("Pinned","","pp","",false,""));
			notifyItemInserted(0);
			mExampleList.add(1,new ExampleItem(currentItem.getpath(),currentItem.getfilename(),"pin",currentItem.getText4(),currentItem.getAlarm(),currentItem.getAlarm1()));
			notifyItemInserted(1);
		}else{
			mExampleList.set(position, new ExampleItem(mExampleList.get(position).getpath(),mExampleList.get(position).getfilename(),"pin1",mExampleList.get(position).getText4(),mExampleList.get(position).getAlarm(),mExampleList.get(position).getAlarm1()));
		    notifyItemChanged(position);
		mExampleList.add(1,new ExampleItem(currentItem.getpath(),currentItem.getfilename(),"pin",currentItem.getText4(),currentItem.getAlarm(),currentItem.getAlarm1()));
		notifyItemInserted(1);	
		}
		
	}
	
	private void Delete(int position,Context c){
		final ExampleItem currentItem = mExampleList.get(position);
        
		MoveTo(position,c,currentItem.getpath()+currentItem.getfilename(),c.getFilesDir().toString()+"/Recycler_bin/"+currentItem.getfilename(),true);
		
		refrech(position);
	}
	private void refrech(int position){
		if(position>=mExampleList.size()){
			int p = mExampleList.size()-1;
			if(mExampleList.get(p).getText3().equals("pp")){
				mExampleList.remove(p);
				notifyItemRemoved(p);
			}
		}else{ 
		if(mExampleList.get(1).getText3().equals("bb")&&mExampleList.get(0).getText3().equals("pp")){
			mExampleList.remove(0);
			notifyItemRemoved(0);
		}
		if(mExampleList.get(position).getText3().equals("pp")&&mExampleList.get(position-1).getText3().equals("pp")){
			mExampleList.remove(position-1);
			notifyItemRemoved(position-1);
		}
		}
		//saveData(context);
	}
	
	
	public void saveData(Context g) {
        SharedPreferences sharedPreferences =  g.getSharedPreferences("shared preferences", g.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
		 aa= new ArrayList<ExampleItem>();
		for(int i=0;i<mExampleList.size();i++){
			if(mExampleList.get(i).getText3().equals("pin")){
				aa.add(new ExampleItem(mExampleList.get(i).getpath(),mExampleList.get(i).getfilename(),"pin",mExampleList.get(i).getText4(),mExampleList.get(i).getAlarm(),mExampleList.get(i).getAlarm1()));
			}
			if(mExampleList.get(i).getAlarm()&&!mExampleList.get(i).getText3().equals("pin")){
				aa.add(new ExampleItem(mExampleList.get(i).getpath(),mExampleList.get(i).getfilename(),mExampleList.get(i).getText3(),mExampleList.get(i).getText4(),mExampleList.get(i).getAlarm(),mExampleList.get(i).getAlarm1()));
			}
			
			}
		Gson gson = new Gson();
        String json = gson.toJson(aa);
        editor.putString("task list1", json);
		editor.apply();
	}
	public void reName(String Path,String Filename,String newFilename) {
	 File file=new File(Path+Filename);
	 File newfile=new File(Path+newFilename);
		file.renameTo(newfile);
}

private void unPin(String filename){
	int p=0;
	while(p<mExampleList.size()){
		String path=mExampleList.get(p).getpath()+mExampleList.get(p).getfilename();
		if(path.equals(filename)&&mExampleList.get(p).getText3().equals("pin")){
			mExampleList.remove(p);
			notifyItemRemoved(p);
			p=p-1;
			if(mExampleList.get(1).getText3().equals("bb")){
				mExampleList.remove(0);notifyItemRemoved(0);
			}
		}
		if(path.equals(filename)&&mExampleList.get(p).getText3().equals("pin1")){
			File f = new File(mExampleList.get(p).getpath()+mExampleList.get(p).getfilename());
			if(f.exists()){
			mExampleList.set(p,new ExampleItem(mExampleList.get(p).getpath(), mExampleList.get(p).getfilename(),""+f.lastModified(), mExampleList.get(p).getText4(),mExampleList.get(p).getAlarm(),mExampleList.get(p).getAlarm1()));
		notifyItemChanged(p);}else{
			mExampleList.remove(p);notifyItemRemoved(p);
		p=p-1;
			}
			}
		p=p+1;
	}
	
	
}
	private void DeletePin(int position,Context c){
		final ExampleItem currentItem = mExampleList.get(position);
		String path=mExampleList.get(position).getpath()+mExampleList.get(position).getfilename();
		File f=new File(currentItem.getpath()+currentItem.getfilename());
		if(f.exists()){
			MoveTo(position,c,currentItem.getpath()+currentItem.getfilename(),c.getFilesDir().toString()+"/Recycler_bin/"+currentItem.getfilename(),true);
		}else{}
		unPin(path);
		refrech(position);
	}

	public void MoveTo(int position,Context context,String Path,String newPath,boolean Delete){
		File file=new File(Path);
		File newfile=new File(newPath);
		if(newfile.exists()){
			if(Delete){
				RestoreTo(mExampleList.get(position).getpath()+mExampleList.get(position).getfilename(),context.getFilesDir()+"/Recycler_bin/",mExampleList.get(position).getfilename());
				mExampleList.remove(position);
				notifyItemRemoved(position);
				}else{
			alertReplace(position,"File exist! replace it?",context,Path,newPath);
				mExampleList.remove(position);
				notifyItemRemoved(position);
		}
			}else{
			file.renameTo(newfile);
			mExampleList.remove(position);
			notifyItemRemoved(position);
			saveData(context);
			
			
		}
	}
	private void alertReplace(final int position,String s1,final Context context,final String Path,final String newPath ){

		AlertDialog alertDialog = new AlertDialog.Builder(context).create();
		alertDialog.setTitle(s1);

		alertDialog.setButton(AlertDialog.BUTTON_NEGATIVE, "NO",
			new DialogInterface.OnClickListener() {
				public void onClick(DialogInterface dialog, int which) {
					dialog.dismiss();

				}
			});
		alertDialog.setButton(AlertDialog.BUTTON_POSITIVE, "YES", new DialogInterface.OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					File file=new File(Path);
					File newfile=new File(newPath);
					file.renameTo(newfile);
					mExampleList.remove(position);
					notifyItemRemoved(position);
					saveData(context);

					// TODO: Implement this method
				}
			});alertDialog.show();

	}
	public boolean FileExists(String path){
		File file=new File(path);
		if(file.exists()){
			return true;
		}
		return false;

	}
	
	private void alertReName(final Context context,final int position){
		final AlertDialog alertDialog = new AlertDialog.Builder(context).create();
		alertDialog.setTitle("Rename");

		final EditText input = new EditText(context);
		input.setFilters(new InputFilter[] { filter });
		input.setFocusable(true);
		alertDialog.setView(input);
		input.setFocusable(true);
		alertDialog.setButton(AlertDialog.BUTTON2, "Exit",
			new DialogInterface.OnClickListener() {
				public void onClick(DialogInterface dialog, int which) {
					alertDialog.dismiss();
				}
			});

		alertDialog.setButton(AlertDialog.BUTTON1, "OK", new DialogInterface.OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					if(!input.getText().toString().equals("")){
						File file=new File(mExampleList.get(position).getpath()+input.getText().toString());
						if(!file.exists()){
							reName(mExampleList.get(position).getpath(),mExampleList.get(position).getfilename(),input.getText().toString());
							RenamePin(mExampleList.get(position).getpath()+mExampleList.get(position).getfilename(),input.getText().toString());
							mExampleList.set(position,new ExampleItem(mExampleList.get(position).getpath(),input.getText().toString(),mExampleList.get(position).getText3(),mExampleList.get(position).getText4(),mExampleList.get(position).getAlarm(),mExampleList.get(position).getAlarm1()));
						    notifyItemChanged(position);
							saveData(context);
							}else{
							Toast.makeText(context,"exist file",Toast.LENGTH_LONG).show();
						}
                 
					}
					alertDialog.dismiss();
					// TODO: Implement this method
				}
			});  

		input.requestFocus();
		alertDialog. getWindow().setSoftInputMode( 
			WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
		alertDialog.show();

	}
	private InputFilter filter = new InputFilter() {

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
			String blockCharacterSet="|\\?*<\":>+[]/'";
            if (source != null && blockCharacterSet.contains(("" + source))) {
                return "";
            }
            return null;
        }
    };
	public void RenamePin(String path,String newFilename){
		for(int i = 0 ;i<mExampleList.size() ; i++){
			if(path.equals(mExampleList.get(i).getpath()+mExampleList.get(i).getfilename())&&mExampleList.get(i).getText3().equals("pin")){
				mExampleList.set(i,new ExampleItem(mExampleList.get(i).getpath(),newFilename,mExampleList.get(i).getText3(),mExampleList.get(i).getText4(),mExampleList.get(i).getAlarm(),mExampleList.get(i).getAlarm1()));
				notifyItemChanged(i);
			}
			
		}
		
	}
	public void RestoreTo(String fullpath,String Path,String newFilename){
		File file = new File(fullpath);
		File newfile = new File(Path+newFilename);
		if (newfile.exists()){
			int i=1;
			while(newfile.exists()){
				newfile=new File(Path+newFilename+" ("+i+")");
				i=i+1;
			}
			
			
		}
		file.renameTo(newfile);
		
	}
	
}
