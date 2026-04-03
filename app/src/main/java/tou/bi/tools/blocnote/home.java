package tou.bi.tools.blocnote;

import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.os.Bundle;
import android.support.v7.widget.*;
import java.util.*;
import android.view.*;
import android.support.design.widget.*;
import android.view.View.*;
import android.widget.*;
import java.io.*;
import android.os.*;
import android.support.v7.app.*;
import android.content.*;
import android.support.v4.app.*;
import android.content.pm.*;
import android.util.*;
import android.support.v4.content.*;
import android.text.*;
import android.widget.AdapterView.*;
import android.graphics.*;
import java.net.*;
import android.net.*;
import android.webkit.*;
import android.graphics.drawable.*;
import android.annotation.*;
import android.support.transition.*;

public class home extends BaseActivity 
{
	private String sort="type";
	private File[] files;Map<String, Integer> myMap;
	private HomeAdapter mAdapter;private boolean open,load;
    private RecyclerView.LayoutManager mLayoutManager;
	ArrayList<mlist> aa1 =new ArrayList<mlist>();private String t2;
	ArrayList<String> name =new ArrayList<String>();
	var var;String filename;//RelativeLayout.LayoutParams parmas;
	EditText t3;	private fragmentPath fragment;
	private static final int PERMISSION_REQUEST_CODE = 100;
	ArrayList<String> aa=new ArrayList<String>();private sortList sortList;
	private RecyclerView mRecyclerView;Button mb2;
	private fragmentSelect fragmentselect;
	private fragmentCoper fragmentCoper;
	private fragmentCoper fragmentCut;
	String blockCharacterSet="|\\?*<\":>+[]/'";
    private Toolbar toolbar;String path,path1,path2;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);
        toolbar = (Toolbar) findViewById(R.id.mainToolbar);
		setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		 myMap = new HashMap<>();sortList=new sortList();
		AppBarLayout abl = findViewById(R.id.homeandroid_support_design_widget_AppBarLayout);
		((CoordinatorLayout.LayoutParams) abl.getLayoutParams()).setBehavior(new FixAppBarLayoutBehavior());
		 Intent v =getIntent();
		load = v.getBooleanExtra("load",false);
		open = v.getBooleanExtra("open",false);
		filename=v.getStringExtra("filename");
	    aa1 =new ArrayList<mlist>();
        setSupportActionBar(toolbar);
		t3=findViewById(R.id.t3);
		var=(var)getApplicationContext();
		path1=Environment.getExternalStorageDirectory().toString();
		aa =new ArrayList<String>();
		name =new ArrayList<String>();
		mRecyclerView=findViewById(R.id.recyclerView1);
		aa.add("fhdhfh");	
		if(savedInstanceState!=null){
			Intent i = new Intent(getApplicationContext(),Splashfirstactivity.class);
			startActivity(i);
			finish();
		}
		path2=Environment.getExternalStorageDirectory().toString()+"/";
		pathefile("/");
        buildRecyclerView();
		if(open){
			t3.setEnabled(false);
		}
		fragment = fragmentPath.newList(Environment.getExternalStorageDirectory().toString());
		getSupportFragmentManager().beginTransaction()
			.replace(R.id.homeFrameLayout1,fragment)
			.commit();
		fragment.setOnclick(new fragmentPath.fragment_Path(){

				@Override
				public void onInputASent(String input,String folder)
				{
					t2=input;
					mAdapter.setSelect(true,t2+"/"+folder);
					derectory(input,0);
					// TODO: Implement this method
				}
			});
		/* fragmentCoper=new fragmentCoper();
		fragmentCoper.setOnclick(new fragmentCoper.onclickBarButton(){

				@Override
				public void onclickBarButton1(boolean cut)
				{
					Toast.makeText(getApplicationContext(), "b1", Toast.LENGTH_LONG).show();
					// TODO: Implement this method
				}

				@Override
				public void onclickBarButton2(boolean cut)
				{Toast.makeText(getApplicationContext(), "b2", Toast.LENGTH_LONG).show();
					// TODO: Implement this method
				}
			});
		fragmentCut=new fragmentCoper();
		fragmentCut.setOnclick(new fragmentCoper.onclickBarButton(){

				@Override
				public void onclickBarButton1(boolean cut)
				{
					Toast.makeText(getApplicationContext(), "cut1", Toast.LENGTH_LONG).show();
					// TODO: Implement this method
				}

				@Override
				public void onclickBarButton2(boolean cut)
				{Toast.makeText(getApplicationContext(), "cut2", Toast.LENGTH_LONG).show();
					// TODO: Implement this method
				}
			});*/
			fragmentselect = new fragmentSelect();
		fragmentselect.setClick(new fragmentSelect.OnClickListener(){

				@Override
				public void cut()
				{
					fragmentCoper=new fragmentCoper().newPath(2,true);
					getSupportFragmentManager().beginTransaction()
						.replace(R.id.homeFrameLayout,fragmentCoper)
						.commit();
					fragmentCoper.setOnclick(new fragmentCoper.onclickBarButton(){

							@Override
							public void onclickBarButton1()
							{
								cancel_fragment();
								// TODO: Implement this method
							}

							@Override
							public void onclickBarButton2()
							{
								Toast.makeText(getApplicationContext(), "cut2"+fragmentCoper.toString(), Toast.LENGTH_LONG).show();
								// TODO: Implement this method
							}
						});
					// TODO: Implement this method
				}

				@Override
				public void coper()
				{

					fragmentCoper=new fragmentCoper().newPath(2,false);
					getSupportFragmentManager().beginTransaction()
						.replace(R.id.homeFrameLayout,fragmentCoper)
						.commit();
					fragmentCoper.setOnclick(new fragmentCoper.onclickBarButton(){

							@Override
							public void onclickBarButton1()
							{
								cancel_fragment();
								// TODO: Implement this method
							}

							@Override
							public void onclickBarButton2()
							{
								Toast.makeText(getApplicationContext(), "coper2"+fragmentCoper.toString(), Toast.LENGTH_LONG).show();
								// TODO: Implement this method
							}
						});
					// TODO: Implement this method
				}

				@Override
				public void option(int ID)
				{
					// TODO: Implement this method
				}

				@Override
				public void delete()
				{
					// TODO: Implement this method
				}

				@Override
				public void share()
				{
					// TODO: Implement this method
				}
			});
		
		t3.setOnFocusChangeListener(new OnFocusChangeListener(){

				@Override
				public void onFocusChange(View p1, boolean p2)
				{
					if(p2){
						if(t3.getText().toString().lastIndexOf(".")!=-1){
						t3.setSelection(0,t3.getText().toString().lastIndexOf("."));}
					}
					// TODO: Implement this method
				}
			});
		mb2=findViewById(R.id.mb2);
		mb2.setOnClickListener(new OnClickListener(){

				@Override
				public void onClick(View p1)
				{
					
					if(!fileExists(t2+"/"+t3.getText().toString())){
						
						var.setHomeResume(true);
						var.setPathSaveas(t2+"/");
					var.setFilenaleSaveas(t3.getText().toString());
					finish();}else{
						alrtdialog("File Exist Replase It");
					}
					// TODO: Implement this method
				}
			});

        t3.setFilters(new InputFilter[] { filter });
			if (open){
				t3.setVisibility(View.INVISIBLE);
				mb2.setVisibility(View.INVISIBLE);
			/*	parmas = (RelativeLayout.LayoutParams)mRecyclerView.getLayoutParams();
				parmas.setMargins(0,0,0,0);
				mRecyclerView.setLayoutParams(parmas);*/
			
				
			}
			
			
		
			
	}
private void cancel_fragment(){
	Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.homeFrameLayout);
	if (currentFragment != null) {
		getSupportFragmentManager().beginTransaction()
			.setCustomAnimations(R.anim.slide_in_bottom, R.anim.fade_out, R.anim.fade_in, R.anim.slide_out_bottom)
			.remove(currentFragment).commit();
	}

	mAdapter.cancelSelect();mAdapter.notifyDataSetChanged();
}
	@Override
	public void onBackPressed()
	{
		 
			
		if(aa.get(0).equals(t2)){
			super.onBackPressed();
			}else if(mAdapter.getSLC()){
	//			new	TransitionManager().beginDelayedTransition((FrameLayout) findViewById(R.id.homeFrameLayout),new Slide(Gravity.BOTTOM));
				cancel_fragment();
				}else	{
			files=null;
			derectory(aa.get(0),0);	
		}
		
		// TODO: Implement this method
		
	}
			

	@Override
	public boolean onCreateOptionsMenu(Menu menu)
	{
		MenuInflater minflate= getMenuInflater();
		minflate.inflate(R.menu.option_menu1,menu);
		// TODO: Implement this method
		return true;
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item)
	{
		switch(item.getItemId()){
			case R.id.item1:
				
				break;
			case R.id.item2:

				break;
			case R.id.item3:

				break;
			case R.id.sortname:
               sort="name";derectory(t2,1);
				item.setChecked(true);
				break;
			case R.id.sorttype:
				sort="type";derectory(t2,1);
				item.setChecked(true);
				break;
			case R.id.sortmodifie:
				sort="modifie";derectory(t2,1);
				item.setChecked(true);
				break;
			case R.id.sortsize:
				sort="size";derectory(t2,1);
				item.setChecked(true);
				break;
			
		}
		// TODO: Implement this method
		return super.onOptionsItemSelected(item);
	}

	@Override
	public boolean onSupportNavigateUp()
	{
		finish();
		// TODO: Implement this method
		return super.onSupportNavigateUp();
	}
	
	
	
	
	
	
	private void pathefile(String dd){
		aa=new ArrayList<String>();
		
		name=new ArrayList<String>();
		aa.add(Environment.getExternalStorageDirectory().toString());
		String path = Environment.getExternalStorageDirectory().toString()+dd;
		File directory = new File(path);

		files = directory.listFiles();
		
		if(files!=null){
			t2=(Environment.getExternalStorageDirectory().toString());

			for (int i = 0; i < files.length; i++)
			{
				if (files[i].isDirectory()){
					aa.add(new String(   path + files[i].getName().toString()));
				}else{
					if(!(files[i].getName().toString().lastIndexOf(".")<0)){
						aa1.add(new mlist(files[i].getName().toString().substring(files[i].getName().toString().lastIndexOf(".")),path + files[i].getName().toString()));}else{
						aa1.add(new mlist("",path + files[i].getName().toString()));
					}
					//name.add(new String( path + files[i].getName().toString()));
				}}}
		Collections.sort(aa1, new Comparator<mlist>(){

				@Override
				public int compare(mlist p1, mlist p2)
				{
					// TODO: Implement this method
					return p1.a1.compareToIgnoreCase(p2.a1);
				}
			});
		for(int i=0;i<aa1.size();i++){
			name.add(aa1.get(i).a2);
		}
		Collections.sort(aa);

		aa.addAll(name);


	}
	private void newfolder1(String p1,String p2,boolean p3) {
		String text = var.getetext();

		String state = Environment.getExternalStorageState();
		if (Environment.MEDIA_MOUNTED.equals(state)) {
			if (Build.VERSION.SDK_INT >= 23) {
				
				if (checkPermission()) {

					File dir = new File(p1);
					dir.mkdir();
					File file = new File(dir,"/"+ p2+".txt");
					if(p3==true){
                        FileOutputStream os = null;
						
						try {
							os = new FileOutputStream(file);
							os.write(text.getBytes());
							os.close();
							
                        } catch (IOException e) {
							e.printStackTrace();
                        }}else{				
						file.mkdir();
					}
				} else {
					requestPermission(); 
					Toast.makeText(this,"Request permission",Toast.LENGTH_LONG).show();
					// Code for permission
				}
			} else {

				File dir = new File(p1);
				dir.mkdir();
				File file = new File(dir,"/"+ p2);
				if(p3==true){
					FileOutputStream os = null;
					try {
                        os = new FileOutputStream(file);
                    //    os.write(text.getBytes());
                        os.close();
					} catch (IOException e) {
                        e.printStackTrace();
					}}else{
					file.mkdir();
				}
			}
		}

	}
	private void alrtdialog(String s1){
		AlertDialog alertDialog = new AlertDialog.Builder(home.this).create();
		alertDialog.setTitle(s1);
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
			LinearLayout.LayoutParams.MATCH_PARENT,
			LinearLayout.LayoutParams.MATCH_PARENT);
		alertDialog.setButton(AlertDialog.BUTTON2, "NO",
			new DialogInterface.OnClickListener() {
				public void onClick(DialogInterface dialog, int which) {
					dialog.dismiss();
				}
			});
		alertDialog.setButton(AlertDialog.BUTTON1, "OK", new DialogInterface.OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					var.setHomeResume(true);
						var.setPathSaveas(t2);
						var.setFilenaleSaveas(t3.getText().toString());
						finish();
					// TODO: Implement this method
				}
			});alertDialog.show();
	}
	///////////////////////////////////--------/////////-////-//////////
	///////////////////////////////////--------/////////-////-//////////
	///////////////////////////////////--------/////////-////-//////////
	///////////////////////////////////--------/////////-////-//////////
	private void requestPermission() {
		if (ActivityCompat.shouldShowRequestPermissionRationale(home.this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE)) {
			Toast.makeText(home.this, "Write External Storage permission allows us to create files. Please allow this permission in App Settings.", Toast.LENGTH_LONG).show();
		} else {
			ActivityCompat.requestPermissions(home.this, new String[]{android.Manifest.permission.WRITE_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);
		}
	}

	@Override
	public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
		switch (requestCode) {
			case PERMISSION_REQUEST_CODE:
				if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
					Log.e("value", "Permission Granted, Now you can use local drive .");
				} else {
					Log.e("value", "Permission Denied, You cannot use local drive .");
				}
				break;
		}
	}
	
	private boolean checkPermission() {
		int result = ContextCompat.checkSelfPermission(home.this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
		if (result == PackageManager.PERMISSION_GRANTED) {
			return true;
		} else {
			return false;
		}
	}
	
	private InputFilter filter = new InputFilter() {

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {

            if (source != null && blockCharacterSet.contains(("" + source))) {
                return "";
            }
            return null;
        }
    };

	public boolean fileExists( String filename) {    
		File file = new File(filename);
		boolean s=true;
		if(file.exists()){
			s=true;
		}else{
			s=false;
		}
		return s;
	}
private void buildRecyclerView(){
	mRecyclerView.setHasFixedSize(true);
	t3.setText(filename+".txt");
	mLayoutManager = new LinearLayoutManager(home.this);
	mAdapter = new HomeAdapter(aa);
	mRecyclerView.setLayoutManager(mLayoutManager);
	mRecyclerView.setAdapter(mAdapter);
	
	mRecyclerView.setItemViewCacheSize(20);
	mRecyclerView.setDrawingCacheEnabled(true);
	mRecyclerView.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
	
	
	mRecyclerView.setOnTouchListener(new OnTouchListener(){

			@Override
			public boolean onTouch(View p1, MotionEvent p2)
			{
				
				t3.clearFocus();
				// TODO: Implement this method
				return false;
			}
		});
	mAdapter.setOnItlemLongClickListener(new HomeAdapter. OnItemLongClickListener(){

			@Override
			public void OnItemLongClickListener(int positoin)
			{
				if(!mAdapter.getSLC()){
					
			//		new	TransitionManager().beginDelayedTransition((FrameLayout) findViewById(R.id.homeFrameLayout),new Slide(Gravity.BOTTOM));
					mAdapter.setTrueSLC();
					
					getSupportFragmentManager().beginTransaction()
					.setCustomAnimations(R.anim.slide_in_bottom, R.anim.fade_out, R.anim.fade_in, R.anim.slide_out_bottom)
						.replace(R.id.homeFrameLayout,fragmentselect)
						.commit();
				//	alert_Default("Open as text",new Intent(getApplicationContext(),layouttext.class),aa.get(positoin));
				}
				// TODO: Implement this method
			}
		});
	mAdapter.setOnItemClickListener(new HomeAdapter.OnItemClickListener(){

			@Override
			public void onitemClick1(int position)
			{
				if(position==0){
					derectory(Environment.getExternalStorageDirectory().toString(),1);
				}else if(position==1){
					
				}
				// TODO: Implement this method
			}


			@Override
			public void onItemClick(final int position)
			{
				
			//****************??************
				// TODO: Implement this method
				t3.clearFocus();
				files=null;
				if(t2.equals(Environment.getExternalStorageDirectory() .toString())&&position==0){
					aa.clear();aa.add("Internel storage");aa.add("SD card");
					mAdapter.notifyDataSetChanged();
				}else{
					path1=aa.get(position);
					//	File directory = new File(path);
					if(new File(path1).isDirectory()){
						mAdapter.setclick(false);
						new Handler().postDelayed(new Runnable(){

								@Override
								public void run()
								{
									if(position!=0){
										LinearLayoutManager layoutManager = (LinearLayoutManager) mRecyclerView.getLayoutManager();
										myMap.put(path1,layoutManager.findLastVisibleItemPosition());
									}else{
										mAdapter.setSelect(true,t2);
									}
									fragment.setTextpath(path1);
									derectory(path1,position);
									mAdapter.setclick(true);	}
							}, 200);
						
						

					}else{

						if (open){
							Intent i =new Intent(getApplicationContext(),layouttext.class);
							final String aastring =aa.get(position);
							/*if (aastring.lastIndexOf("/")<0){
							 }else{
							 i.putExtra("filename",aastring.substring(aastring.lastIndexOf("/")+1));
							 }*/
							String type =aastring.substring(aastring.lastIndexOf("/")+1);
							if(type.lastIndexOf(".")<0){
								type="";
							}else{
								type=type.substring(type.lastIndexOf(".")+1);
								Toast.makeText(getApplicationContext(),type,Toast.LENGTH_LONG).show();
							}
							switch(type.toLowerCase()){

								case "pdf":

								case "dat":case "db":case "log":case "sql":case "tar":case "dbf":

								case "doc":case "docx":

								case "jpeg":case "jpg":case "psd":case "svg":case "tif":case "png":case "bmp":case "ico":case "gif":

								case "mp4":case "flv":case "3gp":case "avi":case "wmv":case "3g2":case "m4v":case "mkv":case "mov":case "mpg":case "mpeg":case "rm":case "vob":case "swf":

								case "mp3":case "aif":case "mid":case "mpa":case "ogg":case "wav":case "wma":

								case "zip":case "7z":case "deb":case "rar":case "rpm":case "gz":case "z":case "pkg":case"arj":

								case "iso":case "bin":case "dmg":case "toast":case "vcd":							
								case "xls":case "xlsx":case "xlsm":										
								case "jar":										
								case "apk":
									//open(type,new File( aa.get(position)));
									//	open_file(aa.get(position));
									break;


								case "text":case "txt":
									opentext(i,aastring);
									break;
								default:
									alert_Default("Open as text",i,aastring);
									break;
							}

						}


					}}
				// TODO: Implement this method
			}
		});
}
	
	private void open(String type,File file){
		MimeTypeMap myMime = MimeTypeMap.getSingleton();
		Intent newIntent = new Intent();
		newIntent.setAction(Intent.ACTION_VIEW);
		String mimeType = myMime.getMimeTypeFromExtension(type.toLowerCase());
		newIntent.setType(mimeType);
		
		//newIntent.setDataAndType(Uri.fromFile(file).normalizeScheme(),mimeType);
		//newIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
		Toast.makeText(this, mimeType, Toast.LENGTH_LONG).show();
		startActivity(Intent.createChooser(newIntent,"Choose an application to open with:"));

	}
	public void open_file(String filename) {
		//File path = new File(getFilesDir(), "dl");
		File file = new File(filename);

		// Get URI and MIME type of file
		Uri uri = FileProvider.getUriForFile(this, "tou.bi.tools.blocnote.files", file);
		String mime = getContentResolver().getType(uri);
		Toast.makeText(this, filename, Toast.LENGTH_LONG).show();
		// Open file with user selected app
		Intent intent = new Intent();
		intent.setAction(Intent.ACTION_VIEW);
		//intent.setDataAndType(uri, mime);
		//intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
		intent.setType(mime);
		intent.setData(uri);
		intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
			.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
		//intent.putExtra(Intent.EXTRA_STREAM,uri);
		//
		startActivity(intent);
	//	startActivity(Intent.createChooser(intent,"ghhh"));
		
		
		
	}
	private void opentext(Intent i,String aastring){
		i.putExtra("filename",aastring.substring(aastring.lastIndexOf("/")+1));
		i.putExtra("path",t2+"/");
		i.putExtra("load",true);
		startActivity(i);
		
	}
	
	
	
	private void derectory (String p1,int positon){
		Integer scroll= myMap.get(t2);
	//	Toast.makeText(getApplicationContext(),""+scroll,Toast.LENGTH_LONG).show();
		files = new File(p1).listFiles();
		if(files!=null){
			t2=p1;
			String[] ps=p1.split("/");
			path2="";
			for(int f=0;f<ps.length-1;f++){
				if(!ps[f].equals("")){
					path2=path2+"/"+ ps[f].toString();
				}}

			aa.clear();ArrayList<String> sortlist;
			for (int i = 0; i < files.length; i++)
			{
				aa.add(p1 +"/"+ files[i].getName().toString());
			}
			if(sort.equals("type")){
				sortlist=sortList.sortType(aa);aa.clear();aa.addAll(sortlist);
			}else if(sort.equals("name")){
				sortlist=sortList.sortName(aa);aa.clear();aa.addAll(sortlist);
			}else if(sort.equals("modifie")){
				sortlist=sortList.sortModifie(aa);aa.clear();aa.addAll(sortlist);
			}else if(sort.equals("size")){
				sortlist=sortList.sortSize(aa);aa.clear();aa.addAll(sortlist);
			}else{
				sortlist=sortList.sortType(aa);aa.clear();aa.addAll(sortlist);
			}
			aa.add(0,path2);
	/*	name=new ArrayList<String>();
			aa1=new ArrayList<mlist>();
			aa.add(path2);
			for (int i = 0; i < files.length; i++)
			{
				if (files[i].isDirectory()){
					aa.add(new String(   p1 +"/"+ files[i].getName().toString()));
				}else{
					if(!(files[i].getName().toString().lastIndexOf(".")<0)){
						aa1.add(new mlist(files[i].getName().toString().substring(files[i].getName().toString().lastIndexOf(".")),p1 +"/"+ files[i].getName().toString()));}else{
						aa1.add(new mlist("",p1 +"/"+ files[i].getName().toString()));
					}
					//name.add(new String( p1 +"/" +files[i].getName().toString()));
				}
			}
			Collections.sort(aa1, new Comparator<mlist>(){
					@Override
					public int compare(mlist p1, mlist p2)
					{
						// TODO: Implement this method
						return p1.a1.compareToIgnoreCase(p2.a1);
					}
				});
			for(int i=0;i<aa1.size();i++){
				name.add(aa1.get(i).a2);
			}
			Collections.sort(aa);
			aa.addAll(name);
			*/
			// mAdapter = new ExampleAdapter(aa);
			// mRecyclerView.setAdapter(mAdapter);


			mAdapter.notifyDataSetChanged();
			if(positon==0){
				if (scroll!=null) {
					mRecyclerView.scrollToPosition(scroll);
				} else {
					mRecyclerView.scrollToPosition(0);
					// handle the case where the key is not present in the Map
				}
			}else{mRecyclerView.scrollToPosition(0);}
						//		mRecyclerView.scrollToPosition(last_position);
			}
			
			
			

	}
	
	private void alert_Default(String s1,final Intent i,final String aastring){
		AlertDialog alertDialog = new AlertDialog.Builder(home.this).create();
		alertDialog.setTitle(s1);
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
			LinearLayout.LayoutParams.MATCH_PARENT,
			LinearLayout.LayoutParams.MATCH_PARENT);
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
					opentext(i,aastring);
					// TODO: Implement this method
				}
			});alertDialog.show();
	}
	
	
	/*class examplerunnable implements Runnable
	{private ArrayList<String> Listaa;
examplerunnable(ArrayList<String> Listaa){
	this.Listaa=Listaa;
}
		@Override
		public void run()
		{
			for(int i=0 ;i<Listaa.size();i++){
				if(!new File(Listaa.get(i)).isDirectory()){
					String type =Listaa.get(i);
					if(type.lastIndexOf(".")<0){
						type="";
					}else{
						type=type.substring(type.lastIndexOf(".")+1);
					}
					switch(type){

						case "pdf":

						case "dat":case "db":case "log":case "sql":case "tar":case "dbf":

						case "doc":case "docx":
break;
						case "jpeg":case "jpg":case "psd":case "svg":case "tif":case "png":case "bmp":case "ico":case "gif": case "dng":
			//	mAdapter.cacheBitmapWithPicassoAndLruCache(Listaa.get(i));
							break;
						case "mp4":case "flv":case "3gp":case "avi":case "wmv":case "3g2":case "m4v":case "mkv":case "mov":case "mpg":case "mpeg":case "rm":case "vob":case "swf":

						case "mp3":case "aif":case "mid":case "mpa":case "ogg":case "wav":case "wma":

						case "zip":case "7z":case "deb":case "rar":case "rpm":case "gz":case "z":case "pkg":case"arj":

						case "iso":case "bin":case "dmg":case "toast":case "vcd":							
						case "xls":case "xlsx":case "xlsm":										
						case "jar":				
							break;
						case "apk":
			mAdapter.cacheDrawable.put(Listaa.get(i),mAdapter.getApkIcon(Listaa.get(i),getApplicationContext()));
							break;


						case "text":case "txt":
							
							break;
						default:
							
							break;
					}
				}
				
			}
			// TODO: Implement this method
		}

		
	}*/
	
	
}
