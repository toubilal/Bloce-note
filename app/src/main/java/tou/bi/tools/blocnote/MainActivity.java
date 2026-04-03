 package tou.bi.tools.blocnote;

import android.content.*;
import android.content.pm.*;
import android.os.*;
import android.support.design.widget.*;
import android.support.v4.app.*;
import android.support.v4.content.*;
import android.support.v4.widget.*;
import android.support.v7.app.*;
import android.content.ClipboardManager;
import android.util.*;
import android.view.*;
import android.widget.*;
import com.google.gson.*;
import com.google.gson.reflect.*;
import java.io.*;
import java.lang.reflect.*;
import java.util.*;
import android.support.v7.widget.RecyclerView;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.widget.Toolbar;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.*;
import android.support.v4.view.*;
import android.text.*;
import android.view.inputmethod.*;
import android.widget.AbsListView.*;
import android.graphics.*;
import android.content.res.*;
import android.app.*;
import android.app.AlertDialog;
import android.icu.text.*;
import android.*;
public class MainActivity extends BaseActivity implements NavigationView.OnNavigationItemSelectedListener
{
	private static final int PERMISSION_REQUEST_CODE = 100;
    private Toolbar toolbar;String path1,path2;
    private DrawerLayout d;private File[] file3;private BroadcastReceiver b;
	private ArrayList<ExampleItem> mExampleList;private int selectPosition=0;
	private NavigationView n;ClipboardManager clibord;//NotificationHalper NotificationHalper;
	private FloatingActionButton fab;private AlertDialog alertDialog1,alertDialog;
    private exampleadapter mAdapter;String blockCharacterSet="|\\?*<\":>+[]/'";
	private Nav_Adapter nav_mAdapter;private ArrayList<String>  nav1;
	private RecyclerView.LayoutManager mLayoutManager;private int year,month,day;
	private RecyclerView.LayoutManager  mLayoutManager1;private long time;
	private DatePicker datePicker;private TimePicker timePicker;Calendar calendar;
	TextView t2;var var;boolean hasBeenPaused = false;
	private RecyclerView mRecyclerView;int jjj=0;private RecyclerView nav_header_RecyclerView;ArrayList<String> nav;
	private ArrayList<ExampleItem> aa;String h;ArrayList <ExampleItem>alarm_list;
	private static final String TAG = "bootreceiver";
	//ArrayList<String> name =new ArrayList<String>();
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        toolbar = (Toolbar) findViewById(R.id.mainToolbar);
        d = findViewById(R.id.mainDrawerLayout);
		n = findViewById(R.id.nav_view);
        fab=findViewById(R.id.fb1);
		setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        var=(var)getApplicationContext();
		loadAlarm();
        ActionBarDrawerToggle t = new ActionBarDrawerToggle(this, d, toolbar, R.string.app_name, R.string.app_name);
		d.setDrawerListener(t);
		t.syncState();
		n.setNavigationItemSelectedListener(this);
		////

		Spinner spinner = findViewById(R.id.spinner1);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
																			 R.array.numbers, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
		spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(){

				@Override
				public void onItemSelected(AdapterView<?> parent, View p2, int position, long p4)
				{
					String text = parent.getItemAtPosition(position).toString();
					Toast.makeText(parent.getContext(), text, Toast.LENGTH_SHORT).show();
					// TODO: Implement this method
				}

				@Override
				public void onNothingSelected(AdapterView<?> p1)
				{

					// TODO: Implement this method
				}
			});
		/////*
		View headerView = n.getHeaderView(0);
		nav_header_RecyclerView=headerView. findViewById(R.id.nav_header_RecyclerView);
		
		nav=new ArrayList<String>();
		nav.add("Mes Notes");
		nav.add("Recycler_bin");
		nav_load();
		buildRecyclerView1();
		nav_mAdapter.setSelectposition(selectPosition);
		for(int i = 0 ;i<nav.size();i++){
			if(!FileExists(getFilesDir()+"/"+ nav.get(i))){
				File f =new File(getFilesDir(),nav.get(i));
				f.mkdir();
		//	Toast.makeText(getApplicationContext(),"ttttt",Toast.LENGTH_LONG).show();
				}else{
		//			Toast.makeText(getApplicationContext(),"77777",Toast.LENGTH_LONG).show();
				}
		}
		
		var.setpath(getFilesDir().toString()+"/"+nav.get(nav_mAdapter.getSelectPosition())+"/");
		
		//	path1=Environment.getExternalStorageDirectory().toString();
		mExampleList = new ArrayList<>();
		loadData("task list1",var.getpath());
		if(selectPosition==1){
		fab.setEnabled(mExampleList.size()>1);
		if(mExampleList.size()<=1){
			fab.setBackgroundTintList(ColorStateList.valueOf(Color.LTGRAY));
		}}
		buildRecyclerView();
		
	    mAdapter.setNav(nav,nav_mAdapter.getSelectPosition());
	///	path2=Environment.getExternalStorageDirectory().toString()+"/";
		IntentFilter intentFilter = new IntentFilter();
		intentFilter.addAction(Intent.ACTION_TIME_TICK);
		b =    new BroadcastReceiver() {
				@Override
				public void onReceive(Context context, Intent intent) {
					mExampleList.clear();
					loadData("task list1",getFilesDir().toString()+"/"+nav.get(nav_mAdapter.getSelectPosition())+"/");
					mAdapter.notifyDataSetChanged();
					saveData();
					mAdapter.saveData(getApplicationContext());
					}
			};
		
		registerReceiver(b,intentFilter);
	}

	

	

	

	@Override
	public boolean onCreateOptionsMenu(Menu menu)
	{
		MenuInflater minflate= getMenuInflater();
		minflate.inflate(R.menu.add_file,menu);
		return true;
		// TODO: Implement this method
		
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item)
	{
		switch(item.getItemId()){
			case R.id.item1:
				Intent i = new Intent(getApplicationContext(),home.class);
				i.putExtra("open",true);
				i.putExtra("load",false);
				startActivity(i);
				break;
			case R.id.item2:
				break;
			case R.id.item3:
				if(checkPermission()){
					Intent i2 =new Intent(getApplicationContext(),home.class);
					i2.putExtra("open",false);
					i2.putExtra("load",true);
					i2.putExtra("filename","Mes notes");
					startActivity(i2);
				}else{
					requestWriteExternalStoragePermission();
				}
				
				break;
		}
		// TODO: Implement this method
		return super.onOptionsItemSelected(item);
	}

	/*public void save(View v) {
        String text = mEditText.getText().toString();
        FileOutputStream fos = null;
        try {
            fos = openFileOutput(FILE_NAME, MODE_PRIVATE);
          
			fos.write(text.getBytes());

            mEditText.getText().clear();
            Toast.makeText(this, "Saved to " + getFilesDir() + "/" + FILE_NAME,
						   Toast.LENGTH_LONG).show();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void load(View v) {
		
        FileInputStream fis = null;

        try {
            fis = openFileInput(FILE_NAME);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String text;
            while ((text = br.readLine()) != null) {
                sb.append(text).append("\n");
            }

            mEditText.setText(sb.toString());

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }*/

	@Override
	public boolean onNavigationItemSelected(MenuItem p1)
	{
		
		switch (p1.getItemId()){
			
			case R.id.nav_Add:
				alrtdialog("add folder");
				
				break;
			case R.id.nav_share:
				break;
			case R.id.nav_apropos:
				break;
					
		}
		d.closeDrawer(GravityCompat.START);


		// TODO: Implement this method
		return true;
	}

	public boolean FileExists(String filename) {    
		File file = new File(filename);
		if(file.exists()){
			return true;
		}
		return false;
	}
	
	public boolean FileExist(String filename) {    
		
	for(int i=0;i<nav.size();i++){

			File file = new File(getFilesDir()+"/"+nav.get(i)+"/"+filename);

			if(file.exists()){
				return true;
			}
		}
		
		return false;
	}
	
	
	
/*public void saveex(View v){
	alrtdialog("Save .txt",true);
}*/
	private boolean checkPermission() {
		int result = ContextCompat.checkSelfPermission(MainActivity.this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
		if (result == PackageManager.PERMISSION_GRANTED) {
			return true;
		} else {
			return false;
		}
	}

	
	private void requestWriteExternalStoragePermission() {
		new AlertDialog.Builder(this)
			.setTitle("Inform and request")
			.setMessage("You need to enable permissions")
			.setPositiveButton("ok", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					int RC_PERMISSION_WRITE_EXTERNAL_STORAGE = 0;
					ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, RC_PERMISSION_WRITE_EXTERNAL_STORAGE);
				}
			})
			.show();

	}
	
	private void requestPermission() {
		if (ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE)) {
			Toast.makeText(MainActivity.this, "Write External Storage permission allows us to create files. Please allow this permission in App Settings.", Toast.LENGTH_LONG).show();
		} else {
			ActivityCompat.requestPermissions(MainActivity.this, new String[]{android.Manifest.permission.WRITE_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);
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

	
	public void newfolder(View v){
		
		/*Intent i =new Intent(getApplicationContext(),home.class);
		startActivity(i);*/
		loadAlarm();
		//SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", MODE_PRIVATE);   
     //   String json = sharedPreferences.getString("alarm2", null);
		Gson gson = new Gson();
	String json=	gson.toJson(alarm_list);
	 Toast.makeText(getApplicationContext(),json,Toast.LENGTH_LONG).show();
	System.out.print(json);
	 //alarm_list.clear();
		//saveAlarme();
		 
		 }
	public void newfolder1(View v){
		//Intent intent = new Intent(this,bootreceiver.class);
		//sendBroadcast(intent);
		Log.d(TAG, "hhhhhhhhhhhhhhh");
		Intent i = new Intent(getApplicationContext(), bootreceiver.class);
		bootreceiver.enqueueWork(this,i);
		
		
		
		//alarm_list.clear();
		//saveAlarme();

	}
	/*private void newfolder1(String p1,String p2,boolean p3) {
    String text = mEditText.getText().toString();

			String state = Environment.getExternalStorageState();
			if (Environment.MEDIA_MOUNTED.equals(state)) {
				if (Build.VERSION.SDK_INT >= 23) {
					
					if (checkPermission()) {
                        
                        File dir = new File(p1);
                        dir.mkdir();
                        File file = new File(dir,"/"+ p2);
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
                        os.write(text.getBytes());
                        os.close();
					} catch (IOException e) {
                        e.printStackTrace();
					}}else{
						file.mkdir();
					}
				}
			}

}*/
	
	/*private void alrtdialog(String s1,final boolean s2){
		AlertDialog alertDialog = new AlertDialog.Builder(MainActivity.this).create();
		alertDialog.setTitle(s1);
		
		final EditText input = new EditText(MainActivity.this);
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
			LinearLayout.LayoutParams.MATCH_PARENT,
			LinearLayout.LayoutParams.MATCH_PARENT);
		input.setLayoutParams(lp);
		alertDialog.setView(input);
		alertDialog.setButton(AlertDialog.BUTTON2, "EXIT",
			new DialogInterface.OnClickListener() {
				public void onClick(DialogInterface dialog, int which) {
					dialog.dismiss();
				}
			});
		alertDialog.setButton(AlertDialog.BUTTON1, "OK", new DialogInterface.OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					if(input!=null){
						newfolder1(t2.getText().toString(),input.getText().toString(),s2);
					}
					// TODO: Implement this method
				}
			});alertDialog.show();
	}*/
	
	
	public void fab(View v){
		if(nav_mAdapter.getSelectPosition()==1){
			alrtdialog1("do you want to empty the recycler_bin ?");
		}else{
		Intent v1 =new Intent(getApplicationContext(),layouttext.class);
		int i=1;
		while(true){
			if(FileExist("NOTE ("+i+")")){
				i=i+1;
			}else{
				v1.putExtra("filename","NOTE ("+i+")");
				v1.putExtra("path",getFilesDir()+"/"+ nav.get(nav_mAdapter.getSelectPosition())+"/");
				v1.putExtra("load",false);
				//var.setpath(getFilesDir().toString()+"/");
			//	var.setfolder(nav.get(nav_mAdapter.getSelectPosition()));
				//var.setfilename("NOTE ("+i+")");
				break;}
		}
	//	newfolder1(var.getpath(),var.getfilename(),true);
	//	aa.add(new mlist1(var.getpath(),var.getfilename(),""));
		var.setload(false);
		//saveData();
		startActivity(v1);//finish();
	}}
	private void saveData() {
        SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
		 nav1=new ArrayList<String>();
		nav1.addAll(nav);nav1.remove(1);nav1.remove(0);
		Gson gson = new Gson();
        String json = gson.toJson(nav1);
		editor.putInt("Selectpos",nav_mAdapter.getSelectPosition());
        editor.putString("task list3", json);
		editor.apply();
}
private void nav_load(){
	
	SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", MODE_PRIVATE);
	Gson gson = new Gson();
	String json = sharedPreferences.getString("task list3", null);
	selectPosition=sharedPreferences.getInt("Selectpos",0);
	if(selectPosition==1){
		fab.setImageResource(R.drawable.ic_delete);
		fab.setColorFilter(Color.WHITE);
	}else{
		fab.setImageResource(R.drawable.ic_add);
	}
	if(json!=null){
		Type type = new TypeToken<ArrayList<String>>() {}.getType();
		nav1 = gson.fromJson(json, type);
		nav.addAll(nav1);
	}
	
}
	private void loadData(String Sharead,String PathFolder) {
		SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString(Sharead, null);
		if(json!=null){
			Type type = new TypeToken<ArrayList<ExampleItem>>() {}.getType();

			aa = gson.fromJson(json, type);
		}
		//////////////////////
		file3 =new File(PathFolder).listFiles();
		long alarm1=new Date().getTime();
		for(int i=0;i<file3.length;i++){
			//file3[i].delete();
			if(!file3[i].isDirectory()){
				mExampleList.add(new ExampleItem(PathFolder,file3[i].getName().toString(),String.valueOf( file3[i].lastModified()),read(PathFolder+   file3[i].getName().toString()),false,""+alarm1));
			}
			}
		
		Collections.sort(mExampleList, new Comparator<ExampleItem>(){

				@Override
				public int compare(ExampleItem p1, ExampleItem p2)
				{
					// TODO: Implement this method
					return p2.getText3().compareToIgnoreCase(p1.getText3());
				}
			});
			////////////><><><>>+>>>>><+<>>>>>><<+>>>//////
			if(nav_mAdapter.getSelectPosition()!=1){
		
				
				
		
		
		
	    int avant = 0, week = 0,hier = 0,lastweek = 0;
		boolean avan=false,wee=false,hie=false,today=false,lastwee=false;
		for(int i=0;i<mExampleList.size();i++){
			
				if(checkday(Long.valueOf(mExampleList.get(i).getText3()))){
					today=true;
					hier=i;week=i;lastweek=i;avant=i;
				}else if(checkhier(Long.valueOf(mExampleList.get(i).getText3()))){
					hie=true;
					week=i;lastweek=i;avant=i;
				}else if(checkweek(Long.valueOf(mExampleList.get(i).getText3()))){
					wee=true;
					lastweek=i;avant=i;
				}else if(checklastweek(Long.valueOf(mExampleList.get(i).getText3()))){
					lastwee=true;
					avant=i;
				}else{
					avan=true;
				}	
				
			}
		int s =mExampleList.size();
		if(avan&&!lastwee&&!wee&&!hie&&!today){mExampleList.add(avant,new ExampleItem("Before","","pp","",false,""));}else if(avan){mExampleList.add(avant+1,new ExampleItem("Before","","pp","",false,""));}
		if(lastwee&&!wee&&!hie&&!today){mExampleList.add(lastweek,new ExampleItem("Last week","","pp","",false,""));}else if(lastwee){mExampleList.add(lastweek+1,new ExampleItem("Last week","","pp","",false,""));}
		if(wee&&!hie&&!today){mExampleList.add(week,new ExampleItem("This week","","pp","",false,""));}else if(wee){mExampleList.add(week+1,new ExampleItem("This week","","pp","",false,""));}
		if(hie&&!today){mExampleList.add(hier,new ExampleItem("Yesterday","","pp","",false,""));}else if(hie){mExampleList.add(hier+1,new ExampleItem("Yesterday","","pp","",false,""));}
		if(today){mExampleList.add(0,new ExampleItem("Today","","pp","",false,""));}	
				mExampleList.add(0,new ExampleItem(nav.get(nav_mAdapter.getSelectPosition()),""+s+" Notes","bb","",false,""));
		if(aa!=null&&aa.size()!=0){
			int ss = 0;
			while(ss<aa.size()){
				if(FileExists(aa.get(ss).getpath()+aa.get(ss).getfilename())){
					aa.set(ss,new ExampleItem(aa.get(ss).getpath(),aa.get(ss).getfilename(),aa.get(ss).getText3(),read(aa.get(ss).getpath()+aa.get(ss).getfilename()),aa.get(ss).getAlarm(),aa.get(ss).getAlarm1()));
					if(killnotify(Long.parseLong( aa.get(ss).getAlarm1()))&&aa.get(ss).getAlarm()){
						aa.remove(ss);
						
						}else{
					ss=ss+1;}
				}else{
					aa.remove(ss);
				}
          
			}
			if(aa.size()!=0){
			int p = 0;
			while(p<mExampleList.size()){
				if(ep(mExampleList.get(p).getpath()+mExampleList.get(p).getfilename())){
					mExampleList.set(p,new ExampleItem(mExampleList.get(p).getpath(),mExampleList.get(p).getfilename(),"pin1",mExampleList.get(p).getText4(),mExampleList.get(p).getAlarm(),mExampleList.get(p).getAlarm1()));
				}
				notifi( mExampleList.get(p).getpath()+mExampleList.get(p).getfilename(),p);
				p=p+1;
			}
			ss=0;
			while(ss<aa.size()){
				if(!aa.get(ss).getText3().equals("pin")){
					aa.remove(ss);
				}else{ss=ss+1;}
			}}
			if(aa.size()!=0){
			aa.add(0,new ExampleItem("Pinned","","pp","",false,""));	
		mExampleList.addAll(0,aa);}}
		////////////////
		}else{
			for(int i = 0 ; i<mExampleList.size();i++){
				mExampleList.set(i,new ExampleItem(mExampleList.get(i).getpath(),mExampleList.get(i).getfilename(),"bin",mExampleList.get(i).getText4(),mExampleList.get(i).getAlarm(),mExampleList.get(i).getAlarm1()));
			}
		
			mExampleList.add(0,new ExampleItem(nav.get(nav_mAdapter.getSelectPosition()),""+mExampleList.size()+" Notes","bb","",false,""));
		}
		
   }

	

	public void buildRecyclerView() {
		
        mRecyclerView = findViewById(R.id.recyclerView);
        mRecyclerView.setHasFixedSize(true);
        mLayoutManager = new LinearLayoutManager(this);
        mAdapter = new exampleadapter(mExampleList);
        mRecyclerView.setLayoutManager(mLayoutManager);
        mRecyclerView.setAdapter(mAdapter);
		mAdapter.saveData(getApplicationContext());
        mAdapter.setOnItemClickListener(new exampleadapter.OnItemClickListener() {

				@Override
				public void onNotifyLongClick(int position)
				{
					Toast.makeText(getApplication(),""+new Date(Long.parseLong( mExampleList.get(position).getAlarm1())),Toast.LENGTH_LONG).show();
					// TODO: Implement this method
				}


				@Override
				public void onNotifyClick(int position)
				{
				
					if(mExampleList.get(position).getAlarm()){
						long id= Long.parseLong(mExampleList.get(position).getAlarm1());
						mExampleList.set(position, new ExampleItem(mExampleList.get(position).getpath(),mExampleList.get(position).getfilename(),mExampleList.get(position).getText3(),mExampleList.get(position).getText4(),false,mExampleList.get(position).getAlarm1()));
						mAdapter.notifyItemChanged(position);
					pinAlarm(mExampleList.get(position).getpath()+mExampleList.get(position).getfilename(),false,mExampleList.get(position).getAlarm1());
					mAdapter.saveData(getApplicationContext());
					cancelAlarm(id);
					}else{
					 date_time_dialog(position);
					 alertDialog.show();
					}
				
					// TODO: Implement this method
				}

				@Override
				public void onItemClick(int position) {
					Intent v1 =new Intent(getApplicationContext(),layouttext.class);
					v1.putExtra("filename",mExampleList.get(position).getfilename());
					v1.putExtra("path",mExampleList.get(position).getpath());
					v1.putExtra("load",true);
					/*Intent v2 =new Intent(getApplicationContext(),layouttext.class);
					Intent v3 =new Intent(getApplicationContext(),layouttext.class);
					Intent v4 =new Intent(getApplicationContext(),layouttext.class);
					startActivity(v2);
					startActivity(v3);
					startActivity(v4);*/
					//var.setfilename(mExampleList.get(position).getfilename());
					//var.setpath(mExampleList.get(position).getpath());
					//var.setfolder(nav.get(nav_mAdapter.getSelectPosition()));
					//var.setload(true);
					if(FileExists(mExampleList.get(position).getpath()+mExampleList.get(position).getfilename())){
						startActivity(v1);
						}else{				
						mAdapter.notifyItemRemoved(position);
						Toast.makeText(getApplicationContext(),"File not found",Toast.LENGTH_LONG).show();
					}
					
					}

				
			});	
    }

	public void buildRecyclerView1() {
         mLayoutManager1 = new LinearLayoutManager(this);
        nav_mAdapter = new Nav_Adapter(nav);
        nav_header_RecyclerView.setLayoutManager(mLayoutManager1);
       nav_header_RecyclerView.setAdapter(nav_mAdapter);
        nav_mAdapter.setOnItemClickListener(new Nav_Adapter.OnItemClickListener(){

				@Override
				public void onItemClick(int position)
				{
					mExampleList.clear();
					loadData("task list1",getFilesDir().toString()+"/"+nav.get(position)+"/");
					mAdapter.notifyDataSetChanged();
					saveData();
					mAdapter.setNav(nav,nav_mAdapter.getSelectPosition());
					if(position==1&&nav.get(position).equals("Recycler_bin")){
						fab.setImageResource(R.drawable.ic_delete);
					    fab.setColorFilter(Color.WHITE);
						if(mExampleList.size()==1){
						fab.setBackgroundTintList(ColorStateList.valueOf(Color.LTGRAY));}
						fab.setEnabled(mExampleList.size()>1);
						}else{
						fab.setImageResource(R.drawable.ic_add);
						fab.setEnabled(true);
							fab.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
						}
					d.closeDrawers();
					// TODO: Implement this method
				}

				@Override
				public void onDelClick(int position)
				{
					if(FileExists(getFilesDir().toString()+"/"+nav.get(position))){
						File f = new File(getFilesDir().toString()+"/"+nav.get(position));
						deleteFolder(f);
					}
					nav.remove(position);
					nav_mAdapter.notifyItemRemoved(position);
					if(position<=nav_mAdapter.getSelectPosition()){
						nav_mAdapter.setSelectposition(position-1);
					mExampleList.clear();
					loadData("task list1",getFilesDir().toString()+"/"+nav.get(position-1)+"/");
					mAdapter.notifyDataSetChanged();
						if(nav_mAdapter.getSelectPosition()==1&&nav.get(nav_mAdapter.getSelectPosition()).equals("Recycler_bin")){
							fab.setImageResource(R.drawable.ic_delete);
							fab.setColorFilter(Color.WHITE);
							if(mExampleList.size()==1){
								fab.setBackgroundTintList(ColorStateList.valueOf(Color.LTGRAY));}
							fab.setEnabled(mExampleList.size()>1);
						}else{
							fab.setImageResource(R.drawable.ic_add);
							fab.setEnabled(true);
							fab.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
						}
					}
					saveData();
					// TODO: Implement this method
				}
			});
	}
	public boolean killnotify(long p1){
		Date c = new Date();
		long p2 = c.getTime();
		return (p1<p2);
	}
	public boolean checkday(long p1){
		Date c =new Date(p1);
		Calendar c2=Calendar.getInstance();c2.setTime(c);
		Calendar c1 = Calendar.getInstance(); // today	
		return (c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR)
			&& c1.get(Calendar.DAY_OF_YEAR) == c2.get(Calendar.DAY_OF_YEAR));
	}
	public boolean checkhier(long p1){
		Date c =new Date(p1);
		Calendar c2=Calendar.getInstance();c2.setTime(c);
		Calendar c1 = Calendar.getInstance(); // today
		c1.add(Calendar.DAY_OF_YEAR, -1);
		//Toast.makeText(this,""+c2.get(Calendar.DAY_OF_YEAR),Toast.LENGTH_LONG).show();
		return (c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR)
			&& c1.get(Calendar.DAY_OF_YEAR) == c2.get(Calendar.DAY_OF_YEAR));
	}
	public boolean checkweek(long p1){
		Date c =new Date(p1);
		Calendar c2=Calendar.getInstance();c2.setTime(c);
		Calendar c1 = Calendar.getInstance(); // today
		return (c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR)
			&& c1.get(Calendar.WEEK_OF_YEAR) == c2.get(Calendar.WEEK_OF_YEAR));
	}
	public boolean checklastweek(long p1){
		Date c =new Date(p1);
		Calendar c2=Calendar.getInstance();c2.setTime(c);
		Calendar c1 = Calendar.getInstance(); // today
		c1.add(Calendar.WEEK_OF_YEAR, -1);
		return (c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR)
			&& c1.get(Calendar.WEEK_OF_YEAR) == c2.get(Calendar.WEEK_OF_YEAR));
	}
	public boolean ep(String p1){
		for(int i=0;i<aa.size();i++){
			String s=(aa.get(i).getpath()+aa.get(i).getfilename());
			if(s.equals( p1)&&!aa.get(i).getAlarm()){
				
				return true;
				
			}
		}
		
		
		return false;
	} 
	
	private String read(String filename) {
        FileInputStream fis = null;
		String text ="";
		StringBuilder sb=null;
        try {
			File file = new File( filename);

			fis = new FileInputStream(file);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
			 sb=new StringBuilder();
            if((text=br.readLine())!=null){
			sb.append(text);
			}

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
		if(sb.length()>40){   
			text=sb.substring(0,39);
		}
		if(text==null){text="   ";}
		
		return text;
	}
	
	
	
	
	private void alrtdialog(String s1){
		int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
		boolean isNightMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES;
		int backgroundColor = isNightMode ? AlertDialog.THEME_DEVICE_DEFAULT_DARK : AlertDialog.THEME_DEVICE_DEFAULT_LIGHT;
		AlertDialog alertDialog = new AlertDialog.Builder(MainActivity.this,backgroundColor).create();
		alertDialog.setTitle(s1);
		
		final EditText input = new EditText(this);
		input.setFilters(new InputFilter[] { filter });
		input.setFocusable(true);
		alertDialog.setView(input);
		input.setFocusable(true);
		alertDialog.setButton(AlertDialog.BUTTON2, "Exit",
			new DialogInterface.OnClickListener() {
				public void onClick(DialogInterface dialog, int which) {
					dialog.dismiss();
				}
			});
			
		alertDialog.setButton(AlertDialog.BUTTON1, "OK", new DialogInterface.OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					if(!input.getText().toString().equals("")){
					
						nav.add(input.getText().toString());
						nav_mAdapter.notifyItemInserted(nav.size()-1);
						nav_mAdapter.setSelectposition(nav.size()-1);
						File f = new File(getFilesDir().toString(),input.getText().toString());
						f.mkdir();
						mAdapter.setNav(nav,nav_mAdapter.getSelectPosition());
						mExampleList.clear();
						loadData("task list1",getFilesDir().toString()+"/"+nav.get(nav_mAdapter.getSelectPosition())+"/");
						mAdapter.notifyDataSetChanged();
						saveData();
					
					}
					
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

            if (source != null && blockCharacterSet.contains(("" + source))) {
                return "";
            }
            return null;
        }
    };
	private void alrtdialog1(String s1){
		AlertDialog alertDialog = new AlertDialog.Builder(MainActivity.this).create();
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
					if(FileExists(getFilesDir().toString()+"/"+nav.get(1))){
						File f = new File(getFilesDir().toString()+"/"+nav.get(1));
					//	deleteFile("/"+nav.get(1));
						//f.delete();
						deleteFolder(f);
						f.mkdir();
						Toast.makeText(getApplicationContext(),"Delete",Toast.LENGTH_LONG).show();
					}else{
						File f = new File(getFilesDir().toString()+"/"+nav.get(1));
						f.mkdir();
					}
					mExampleList.clear();
					loadData("task list1",getFilesDir().toString()+"/"+nav.get(1)+"/");
					mAdapter.notifyDataSetChanged();
					saveData();
					// TODO: Implement this method
				}
			});alertDialog.show();
	}
	public void deleteFolder(File dir){
		if (dir.isDirectory()) 
		{
			String[] children = dir.list();
			for (int i = 0; i < children.length; i++)
			{
				new File(dir, children[i]).delete();
			}dir.delete();
		}
	}
	public void notifi(String Path,int p){		
		for(int i = 0 ; i < aa.size() ; i++){
			if(Path.equals(aa.get(i).getpath()+aa.get(i).getfilename())&&aa.get(i).getAlarm()){
				mExampleList.set(p,new ExampleItem(mExampleList.get(p).getpath(),mExampleList.get(p).getfilename(),mExampleList.get(p).getText3(),mExampleList.get(p).getText4(),aa.get(i).getAlarm(),aa.get(i).getAlarm1()));
			}		
		}	
	}
	public void date_time_dialog(final int position){
		int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
		 boolean isNightMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES;
		int backgroundColor = isNightMode ? AlertDialog.THEME_DEVICE_DEFAULT_DARK : AlertDialog.THEME_DEVICE_DEFAULT_LIGHT;
		final View dialogView1 = View.inflate(MainActivity.this, R.layout.tdialog, null);
		alertDialog1 = new AlertDialog.Builder(MainActivity.this,backgroundColor).create();
		final View dialogView = View.inflate(MainActivity.this, R.layout.ddialog, null);
		alertDialog = new AlertDialog.Builder(MainActivity.this, backgroundColor   ).create();
		datePicker = (DatePicker) dialogView.findViewById(R.id.date_picker);
		timePicker = (TimePicker) dialogView1.findViewById(R.id.time_picker);
		calendar = new GregorianCalendar();
		alertDialog.setButton(AlertDialog.BUTTON_POSITIVE, "SET", new DialogInterface.OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{

					year=datePicker.getYear();
					month=datePicker.getMonth();
					day=datePicker.getDayOfMonth();
					alertDialog1.show();
					// TODO: Implement this method
					alertDialog.dismiss();
					
					// TODO: Implement this method
				}
			});
		
		alertDialog.setView(dialogView);
		alertDialog1.setButton(AlertDialog.BUTTON_POSITIVE, "Set", new DialogInterface.OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					calendar.set(year,month,day,
								 timePicker.getCurrentHour(),
								 timePicker.getCurrentMinute(),Calendar.SECOND);
					time = calendar.getTimeInMillis();
					startAlarm(mExampleList.get(position).getpath(),mExampleList.get(position).getfilename(),String.valueOf(time));
					//
					mExampleList.set(position, new ExampleItem(mExampleList.get(position).getpath(),mExampleList.get(position).getfilename(),mExampleList.get(position).getText3(),mExampleList.get(position).getText4(),true,String.valueOf(time)));
					mAdapter.notifyItemChanged(position);			
					pinAlarm(mExampleList.get(position).getpath()+mExampleList.get(position).getfilename(),true,String.valueOf( time));
					mAdapter.saveData(getApplicationContext());
					Toast.makeText(getApplication(),""+new Date(time),Toast.LENGTH_LONG).show();
					alertDialog1.dismiss();
					
					// TODO: Implement this method
				}
			});
		
		alertDialog1.setView(dialogView1);
	}
	public void pinAlarm(String path,boolean alarm,String alarm1){
		int g = 0;
		while(g<mExampleList.size()){
			if(path.equals(mExampleList.get(g).getpath()+mExampleList.get(g).getfilename())){
				mExampleList.set(g,new ExampleItem(mExampleList.get(g).getpath(),mExampleList.get(g).getfilename(),mExampleList.get(g).getText3(),mExampleList.get(g).getText4(),alarm,alarm1));
				mAdapter.notifyItemChanged(g);
			}
			g=g+1;
		}
		
		
	}
	
	
	private void startAlarm(String path,String name,String alarm1) {
		Calendar c = Calendar.getInstance();
		c.setTimeInMillis(time);
		int id = (int) time;
		AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(getApplicationContext(), MyReceiver.class);
        intent.putExtra("title",name);//intent.putExtra("message",Text);
		intent.putExtra("id",alarm1);//intent.putExtra("name","jjj");	
		intent.putExtra("path",path);
		PendingIntent pendingIntent = PendingIntent.getBroadcast(getApplicationContext(), id, intent, 0);
    //    if (c.before(Calendar.getInstance())) 
       //     c.add(Calendar.DATE, 1);
	   c.add(Calendar.SECOND,-c.SECOND);
	   alarmManager.setExact(AlarmManager.RTC_WAKEUP, c.getTimeInMillis(), pendingIntent);
       loadAlarm();
		alarm_list.add(new ExampleItem(getFilesDir()+"/"+nav.get(nav_mAdapter.getSelectPosition())+"/",name,"","",true,alarm1));
		saveAlarme();
	   }

    private void cancelAlarm(long id) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this, MyReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this,(int) id, intent, 0);
        alarmManager.cancel(pendingIntent);
		deletealarm(String.valueOf(id));
		saveAlarme();
    //  mTextView.setText("Alarm canceled");
    }

	@Override
	protected void onResume()
	{
		
		mExampleList.clear();
		loadData("task list1",getFilesDir().toString()+"/"+nav.get(nav_mAdapter.getSelectPosition())+"/");
		mAdapter.notifyDataSetChanged();
		saveData();
		if(var.getHomeResume()){
			save_note savenote_class =new save_note();
		savenote_class.	saveas(getApplicationContext(),var.getPathSaveas(),var.getFilenaleSaveas(),true,notes_toJson());
			var.setHomeResume(false);
			//var.setfilename(var.getFilenaleSaveas());var.setpath(var.getPathSaveas());
			var.setRecyclerviewResume(true);
		}
		//mAdapter.setNav(nav,nav_mAdapter.getSelectPosition());
		
		// TODO: Implement this method
		super.onResume();
	}
	/*public void setmExamplelist(ArrayList<ExampleItem> mExample){
		mExampleList.clear();
		mExampleList.addAll(mExample);
	}*/
	public void deletealarm(String id){
		if(alarm_list.size()>0){
			for(int i=0;i<alarm_list.size();i++){
				if(id.equals( alarm_list.get(i).getAlarm1())){
				alarm_list.remove(i);i--;
				}
			}	
		}
		saveAlarme();
	}
	public void loadAlarm(){
		alarm_list=new ArrayList<>();
		ArrayList<ExampleItem> alarm_list1 = null;
		SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("alarm2", null);
		if(json!=null){
			Type type = new TypeToken<ArrayList<ExampleItem>>() {}.getType();

			alarm_list1 = gson.fromJson(json, type);
		}
		if(alarm_list1!=null){
			alarm_list.addAll(alarm_list1);
		}
	}
	public void saveAlarme(){
		SharedPreferences sharedPreferences =  getSharedPreferences("shared preferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson=new Gson();
	    String json=gson.toJson(alarm_list);
		editor.putString("alarm2",json);
		editor.apply();
			
	}
	
	private String load_notes(String path){
		load load_class = new load();
	return	load_class.load(path);
	}
	
	private String notes_toJson(){
		ArrayList<mlist> list_note1 =new ArrayList<mlist>();
	    
		File[] f = new File(getFilesDir()+"/").listFiles();
		
		for(int i=0 ; i<f.length;i++){
	       if(f[i].isDirectory()){
	//		   Toast.makeText(getApplicationContext(),""+f[i].listFiles().length,Toast.LENGTH_LONG).show();
			ArrayList<mlist> list_note2 = new ArrayList<mlist>();
			File[] f2 = f[i].listFiles();
			//   Toast.makeText(getApplicationContext(),""+"hhh"+f2.length,Toast.LENGTH_LONG).show();
			   
				for(int j = 0; j <f2.length; j++){
	
				   list_note2.add(new mlist(f2[i].getName(),load_notes(getFilesDir().toPath()+"/"+f[i].getName()+"/"+f2[j].getName())));
		//		   Toast.makeText(getApplicationContext(),""+load_notes(getFilesDir().toPath()+"/"+f[i].getName()+"/"+f2[j].getName())+f2.length,Toast.LENGTH_LONG).show();
			//	Log.d("bilal",load_notes(getFilesDir()+"/"+f2[j].getName()));
				}
			 if(f2.length!=0){
				 Gson gson =new Gson();
			     String s=	 gson.toJson(list_note2);
				 list_note1.add(new mlist(f[i].getName(),s));
			 }
			}
		}
		Gson gson2 =new Gson();
		if(list_note1!=null){
			return	 gson2.toJson(list_note1);
		}
	return null;
	}
	private void load_note(String path){
		Gson g =new Gson();
		String j = load_notes(path);
		Type t =new TypeToken<ArrayList<mlist>>(){}.getType();
		ArrayList<mlist> array ;
		array =g.fromJson (j,t);
		if(array!=null){
			
			for(int i =0;i<array.size();i++){
				new File(getFilesDir().getPath()+"/"+  array.get(i).a1).mkdir();
				ArrayList<mlist> array1 ;
				String json = array.get(i).a2;
				array1= g.fromJson(json,t);
				save_note savenote_class =new save_note();
			for(int i1=0;i1<array1.size();i1++){
				savenote_class.saveas(getApplicationContext(),getFilesDir().toPath()+"/"+array.get(i).a1,rename(getFilesDir().toPath()+"/"+array.get(i).a1,array1.get(i1).a1),true,array1.get(i1).a2);
				
				
		//		savenote_class.saveas(getApplicationContext(),getFilesDir().toString(),array1.get(i1).a1,true,array1.get(i1).a2);
			}
				}
		}
	}
	
	public String rename(String path,String filename){
		String s ="";int i =0;
		while(true){
		if(FileExists(path+"/"+filename+s)){
			i=i+1;
			s=" ("+i+")";
		}else{break;}
		}
		
		return filename+s;
	}
	
	
	
}
