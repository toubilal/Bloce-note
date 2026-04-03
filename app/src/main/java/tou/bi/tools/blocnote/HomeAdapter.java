package tou.bi.tools.blocnote;
import android.support.v7.widget.*;
import java.util.*;
import android.widget.*;
import android.view.*;
import java.io.*;
import android.graphics.*;
import android.widget.AdapterView.*;
import android.support.v7.widget.PopupMenu;
import android.graphics.drawable.*;
import android.content.pm.*;
import android.util.*;
import android.content.*;
import android.os.*;
import com.bumptech.glide.*;
import android.content.pm.PackageManager.*;
import android.webkit.*;
import android.net.*;
import android.icu.text.*;
import android.support.v4.content.*;
import android.support.transition.*;
import android.view.animation.*;
import android.content.res.*;




public class HomeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private ArrayList<String> mExampleList;
	private boolean select;private String Str_select;
	private boolean slc=false;
	public LruCache<String, Integer> cacheItems = new LruCache<>(100);
	private OnItemClickListener mListener;
	DecimalFormat df = new DecimalFormat("0.00");
	private OnItemLongClickListener mLongListener;
	private boolean click=true;
	private Map<String,Boolean> myMap = new HashMap<>();
	public interface OnItemLongClickListener{
		void OnItemLongClickListener(int positoin);
	}
	
	public interface OnItemClickListener {
        void onItemClick(int position);
		void onitemClick1(int position);
    }
	public void cancelSelect(){
		this.slc=false;intializeArray();
	}
	public void setTrueSLC(){
		slc=true;
	}
	public boolean getSLC(){
		return slc;
	}
	public void setSelect(boolean select,String Str_select){
		this.select=select;this.Str_select=Str_select;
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
	public  class HomeAdapter1 extends RecyclerView.ViewHolder {
		public ImageView mImageView;
		public TextView mTextView1;public LinearLayout mLinear;
		public TextView mTextView2;public ImageButton mImageButton;
		public HomeAdapter1(final View itemView1,final OnItemClickListener listener) {
			super(itemView1);
			
			mImageView=itemView1.findViewById(R.id.list_home_row2ImageView);
			mTextView1=itemView1.findViewById(R.id.list_home_row2TextView1);
			mTextView2=itemView1.findViewById(R.id.list_home_row2TextView2);
			itemView1.setOnClickListener(new View.OnClickListener(){

					@Override
					public void onClick(View p1)
					{
						if (listener != null ) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION&&click) {
									listener.onitemClick1(position);
							}
						}
						// TODO: Implement this method
					}
				});
			
			
			}}
	public  class HomeAdapter extends RecyclerView.ViewHolder {
		public ImageView mImageView,mImageView1;
		public TextView mTextView1;public LinearLayout mLinear;
		public TextView mTextView2;public CardView mCard;public TextView mTextView3;
		public HomeAdapter(final View itemView,final OnItemClickListener listener) {
			super(itemView);
		mLinear=itemView.findViewById(R.id.list_home_rowLinearLayout);
		itemView.setOnLongClickListener(new View.OnLongClickListener(){

					@Override
					public boolean onLongClick(View p1)
					{
						if (mLongListener != null) {
							int position = getAdapterPosition();
							if (position != RecyclerView.NO_POSITION&&click&&!slc) {
								TransitionManager transition=new TransitionManager();
								mLongListener.OnItemLongClickListener(position);
								transition.beginDelayedTransition(mCard,new AutoTransition());
								intializeArray();
								mSelectedItems[position]=true;
								mImageView1.setVisibility(View.VISIBLE);
								mCard.setCardBackgroundColor(Color.LTGRAY);
								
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
							if (position != RecyclerView.NO_POSITION&&click&&!slc) {
								if(new File(mExampleList.get(position)).isDirectory()){
									cacheItems.evictAll();
								}
								listener.onItemClick(position);
							}else if (position != RecyclerView.NO_POSITION&&click&&slc){
								TransitionManager transition=new TransitionManager();
								transition.beginDelayedTransition(mCard,new AutoTransition());
								mSelectedItems[position] = !mSelectedItems[position];
								if(mSelectedItems[position]){
									mImageView1.setVisibility(View.VISIBLE);
								    mCard.setCardBackgroundColor(Color.LTGRAY);
								}else{
									mImageView1.setVisibility(View.GONE);
									mCard.setCardBackgroundColor(Color.WHITE);
								}
							}
						}
					}
				});
			mImageView = itemView.findViewById(R.id.list_home_rowImageView);
			mTextView1 = itemView.findViewById(R.id.list_home_rowTextView1);
			mImageView1=itemView.findViewById(R.id.list_home_rowImageView1);
			mCard=itemView.findViewById(R.id.list_home_rowandroid_support_v7_widget_CardView);
			mTextView2 = itemView.findViewById(R.id.list_home_rowTextView2);
			mTextView3 = itemView.findViewById(R.id.list_home_rowTextView3);
		}
	}
	public HomeAdapter(ArrayList<String> aa) {
		mExampleList = aa;
	}
	@Override
    public int getItemViewType(int position) {
		if(mExampleList.get(0).equals("Internel storage")){
			return 1;
		}else{
		return 0;
		}
	}
	
	@Override
	public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
		switch(viewType){
		case 0 :return  new HomeAdapter(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_home_row, parent, false),mListener);
			case 1:return  new HomeAdapter1(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_home_row2, parent, false),mListener);
		}return null;
	}
	@Override
	public void onBindViewHolder(final RecyclerView.ViewHolder holde, final int position)  {
				//////////////////////////////
		//////////////////////////////
        switch(holde.getItemViewType()){
			case 1:
				final HomeAdapter1 holder1 = (HomeAdapter1)holde;
				select=false;
				if(position==0){
					holder1.mImageView.setImageResource(R.drawable.ic_storage);
			
					File externalStorage = Environment.getExternalStorageDirectory();
					StatFs stat = new StatFs(externalStorage.getAbsolutePath());
					long blockSize = stat.getBlockSizeLong();
					long totalBlocks = stat.getBlockCount();
					long availableBlocks = stat.getAvailableBlocksLong();
					long usedBlocks = totalBlocks - availableBlocks;

					double totalGB = (double) (blockSize * totalBlocks) / (1024 * 1024 * 1024);
					double usedGB = (double) (blockSize * usedBlocks) / (1024 * 1024 * 1024);
					
					holder1.mTextView2.setText(df.format(usedGB)+"  /  "+df.format(totalGB));
				}else if(position==1){
					
						File[] externalDirs = ContextCompat.getExternalFilesDirs(holder1.itemView.getContext(), null);
						File primaryExternalDir = externalDirs[0];
						String sdCardPath =null;
// check if the primary external dir is the internal storage, and if so, look for an SD card
						if (Environment.isExternalStorageEmulated(primaryExternalDir)) {
							
							for (int i = 1; i < externalDirs.length; i++) {
								File externalDir = externalDirs[i];
								if (externalDir != null) {
									// found a removable SD card
									File sdCardDir = externalDir.getParentFile();
									 sdCardPath = sdCardDir.getAbsolutePath();
									// use the sdCardPath here
									break;
								}
							}
						} else {
						//	String externalDirPath = primaryExternalDir.getAbsolutePath();
							// use the externalDirPath here
						}
						if(sdCardPath!=null){
						StatFs stat = new StatFs(sdCardPath);
						long blockSize = stat.getBlockSizeLong();
						long totalBlocks = stat.getBlockCount();
						long availableBlocks = stat.getAvailableBlocksLong();
						long usedBlocks = totalBlocks - availableBlocks;
						double totalGB = (double) (blockSize * totalBlocks) / (1024 * 1024 * 1024);
						double usedGB = (double) (blockSize * usedBlocks) / (1024 * 1024 * 1024);
						holder1.mTextView2.setText( df.format(usedGB)+" / "+df.format(totalGB));
							holder1.mTextView2.setText("inserted");
						}else{
							holder1.mTextView2.setText("Not inserted");
						}
						
						// SD card is mounted and ready to use
					
						
						// SD card is either unmounted or not available
					
					
					holder1.mImageView.setImageResource(R.drawable.ic_sd);
				}
				holder1.mTextView1.setText(mExampleList.get(position));
				break;
		case 0 :
		final HomeAdapter holder = (HomeAdapter)holde;
				int nightModeFlags =holder.itemView.getContext(). getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
				boolean isNightMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES;
				final int backgroundColor = isNightMode ? ContextCompat.getColor(holder.itemView.getContext(), R.color.colorBackground) : ContextCompat.getColor(holder.itemView.getContext(), R.color.colorBackground);
				int backgroundtext = isNightMode ? ContextCompat.getColor(holder.itemView.getContext(), R.color.colorText) : ContextCompat.getColor(holder.itemView.getContext(), R.color.colorText);
				
		
		
		final String aastring =mExampleList.get(position);
		if(select&&mExampleList.get(position).equals(Str_select)){
			holder.mCard.setCardBackgroundColor(Color.parseColor("#FFCFF2FF"));
			select=false;
			new Handler().postDelayed(new Runnable(){

					@Override
					public void run()
					{
						holder.mCard.setCardBackgroundColor(backgroundColor);
						
						notifyItemChanged(position);
						// TODO: Implement this method
					}
				}, 500);
		}else{
			holder.mCard.setCardBackgroundColor(backgroundColor);
		}
		if(slc&&mSelectedItems[position]){
			holder. mImageView1.setVisibility(View.VISIBLE);
			holder.mCard.setCardBackgroundColor(Color.LTGRAY);
		}else{
		holder.	 mImageView1.setVisibility(View.GONE);
			holder.mCard.setCardBackgroundColor(backgroundColor);
		}
		if(position==0){
			holder.mTextView1.setText("....");
		}else{
			if (aastring.lastIndexOf("/")<0){
			}else{
				holder.mTextView1.setText(aastring.substring(aastring.lastIndexOf("/")+1));}
		}
		final File directory = new File(mExampleList.get(position));
				holder.mTextView1.setSelected(true);
				Date lastModifiedDate = new Date(directory.lastModified());
				SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy | HH:mm");
				String formattedDateTime = dateFormat.format(lastModifiedDate);
				holder.mTextView2.setText(formattedDateTime);
		if(directory.isDirectory()){
			holder.mTextView3.setVisibility(View.VISIBLE);
			final Integer items =cacheItems.get(mExampleList.get(position));
			if(items!=null){
				holder.mTextView3.setText(String.valueOf(  items+" items"));
			}else{
			new Thread(new Runnable() {
					@Override
					public void run() {
						Integer item = 0;
						try {
							item = directory.listFiles().length;
						} catch (Exception e) {
							// handle the exception
						}

						cacheItems.put(mExampleList.get(position), item);

						final Integer finalItem = item;
						holder.mTextView3.post(new Runnable() {
								@Override
								public void run() {
									holder.mTextView3.setText(String.valueOf(finalItem + " items"));
								}
							});
						
					}
				}).start();}
			if(directory.toPath().toString().equals(Environment.getExternalStorageDirectory().toString()+"/Download")){
				holder.mImageView.setImageResource(R.drawable.ic_download);
			}else if(directory.toPath().toString().equals(Environment.getExternalStorageDirectory().toString()+"/DCIM")){
				holder.mImageView.setImageResource(R.drawable.ic_dcim);
			}else if(directory.toPath().toString().equals(Environment.getExternalStorageDirectory().toString()+"/Documents")){
				holder.mImageView.setImageResource(R.drawable.ic_documents);
			}else if(directory.toPath().toString().equals(Environment.getExternalStorageDirectory().toString()+"/Android")){
				holder.mImageView.setImageResource(R.drawable.ic_settings);
			}else if(directory.toPath().toString().equals(Environment.getExternalStorageDirectory().toString()+"/Movies")){
				holder.mImageView.setImageResource(R.drawable.ic_movies);
			}else if(directory.toPath().toString().equals(Environment.getExternalStorageDirectory().toString()+"/Music")){
				holder.mImageView.setImageResource(R.drawable.ic_music);
			}else if(directory.toPath().toString().equals(Environment.getExternalStorageDirectory().toString()+"/Pictures")){
				holder.mImageView.setImageResource(R.drawable.ic_pictures);
			}else{holder.mImageView.setImageResource(R.drawable.ic_folder);}
			
			
			
		}else{
holder.mTextView3.setVisibility(View.GONE);

		    int	lastindex=aastring.lastIndexOf(".")+1;
			if(lastindex>=0){
				switch(aastring.substring(lastindex).toLowerCase()){
					case "txt":
						holder.mImageView.setImageResource(R.drawable.ic_txt);
						break;
					case "pdf":
					holder.mImageView.setImageResource(R.drawable.ic_pdf);
						break;
					case "xml":case "dat":case "db":case "log":case "sql":case "tar":case "dbf":
						
						holder.mImageView.setImageResource(R.drawable.ic_xml);
						break;
					case "doc":case "docx":
						
						holder.mImageView.setImageResource(R.drawable.ic_doc);
						break;	
					case "jpeg":case "jpg":case "psd":case "svg":case "tif":case "png":case "bmp":case "ico":case "gif":case "dng":case "heic":
						File filePic=new File(mExampleList.get(position));
						if(filePic.exists()){
							Glide.with(holder.itemView.getContext())
								.load(filePic)
								.placeholder(R.drawable.ic_jpg)
									   .override(100, 100)
								.into(holder.mImageView);
						}
						
						break;
					case "mp4":case "flv":case "3gp":case "avi":case "wmv":case "3g2":case "m4v":case "mkv":case "mov":case "mpg":case "mpeg":case "rm":case "vob":case "swf":
						File fileVideo=new File(mExampleList.get(position));
						if(fileVideo.exists()){
							Glide.with(holder.itemView.getContext())
								.load(fileVideo)
								.placeholder(R.drawable.ic_mp4)
								.override(100, 100)
								.into(holder.mImageView);
						}
						break;
					case "mp3":case "aif":case "mid":case "mpa":case "ogg":case "wav":case "wma":
						holder.mImageView.setImageResource(R.drawable.ic_mp3);
						break;
					case "zip":case "7z":case "deb":case "rar":case "rpm":case "gz":case "z":case "pkg":case"arj":
						
						holder.mImageView.setImageResource(R.drawable.ic_zip);
						break;
					case "iso":case "bin":case "dmg":case "toast":case "vcd":
						holder.mImageView.setImageResource(R.drawable.ic_zip);
						break;
					case "xls":case "xlsx":case "xlsm":
						holder.mImageView.setImageResource(R.drawable.ic_xls);
						break;
					case "jar":
						holder.mImageView.setImageResource(R.drawable.ic_zip);
						break;
					case "apk":
						Drawable drawable = cacheDrawable.get(mExampleList.get(position));
						if(drawable!=null){
							holder.mImageView.setImageDrawable(drawable);
						}else{
							holder.mImageView.setImageResource(R.drawable.ic_apk);
						

// Load the actual icon from the APK in the background
							new Thread(new Runnable() {
									@Override
									public void run() {
										final Drawable icon = getApkIcon(mExampleList.get(position), holder.itemView.getContext());
										cacheDrawable.put(mExampleList.get(position), icon);
										// Update the ImageView on the main thread
										holder.mImageView.post(new Runnable() {
												@Override
												public void run() {
													if (icon != null) {
														holder.mImageView.setImageDrawable(icon);
													}
												}
											});
									}
								}).start();
						}
						// Set the default icon as the placeholder
						
						
						
						// Get the PackageManager
						
		
// Get the ApplicationInfo for the APK file
						

// Get the icon for the application
						

// Load the icon into an ImageView using Glide
						
						
						//	bindicon(mExampleList.get(position),holder.mImageView,holder.itemView.getContext());	
						break;



					default:
						holder.mImageView.setImageResource(R.drawable.ic_file);
						break;
				}
			} 

		}
		
				if(directory.isHidden()){holder.mImageView.setImageAlpha(120);}else{holder.mImageView.setImageAlpha(255);}
	}}
	@Override
	public int getItemCount() {
		return mExampleList.size();
	}
	
	
	
	public LruCache<String, Drawable> cacheDrawable = new LruCache<>(100);
	public Drawable getApkIcon(String apkPath,Context context) {
		
		PackageManager pm =context.   getPackageManager();
		PackageInfo info = pm.getPackageArchiveInfo(apkPath, PackageManager.GET_ACTIVITIES);
		if (info != null) {
			ApplicationInfo appInfo = info.applicationInfo;
			appInfo.sourceDir = apkPath;
			appInfo.publicSourceDir = apkPath;
			try {
				return appInfo.loadIcon(pm);
			} catch (OutOfMemoryError e) {
				Log.e("ApkIconLoader", e.toString());
			}
		}
		return null;
	}
	private boolean[] mSelectedItems;
	private void intializeArray(){
// Initialize the array with false values for each item
		mSelectedItems = new boolean[mExampleList.size()];
		Arrays.fill(mSelectedItems, false);
	}
	public ArrayList<String> getSelectedList(){
		// You can then loop through the array to get the list of selected items
		ArrayList<String> selectedItems = new ArrayList<>();
		for (int i = 0; i < mSelectedItems.length; i++) {
			if (mSelectedItems[i]) {
				selectedItems.add(mExampleList.get(i));
			}
		}
		return selectedItems;
	}
	
	
	
	

}
