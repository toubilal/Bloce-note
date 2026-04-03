package tou.bi.tools.blocnote;

import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.os.*;
import android.support.v4.app.*;
import android.support.v4.content.*;
import android.support.v7.app.*;
import android.support.v7.widget.*;
import android.text.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.inputmethod.*;
import android.widget.*;
import java.io.*;
import android.content.ClipboardManager;
import android.support.v7.widget.Toolbar;
import android.text.style.*;
import java.util.regex.*;
import com.google.gson.*;
import java.util.*;
import java.lang.reflect.*;
import com.google.gson.reflect.*;
import android.view.ScaleGestureDetector.*;
import android.*;
import android.support.v4.widget.*;
import android.transition.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.res.*;



public class layouttext extends BaseActivity implements View.OnClickListener
{private static final String TAG = "TAG";
	private static final int PERMISSION_REQUEST_CODE = 100;StringBuilder ed1;String ed;
	ImageButton im1,im2,im3,im4,im5,im6;String clip;EditText sedittext;ImageButton btnext,btnprev,btncancel,btnx,btnx2,btnremp;TextView stextview;
	private EditText editText1,sedittext1;ClipboardManager clibord;int first=0;int last=0;
	ArrayList<mlist1> aa =new ArrayList<mlist1>();String text1;boolean save=false;String path,filename;boolean load;
	int w;HorizontalScrollView scroll;LinearLayout l2,l3;Spannable wordtoSpan;
	var var;Handler handler;Runnable r ;String searchQuery,replaceQuery;Button btn_remp,btn_remplace_all;
	int actionBarHeight,r1=0,r2=0, r3 = 0;;RelativeLayout layout;RelativeLayout.LayoutParams params;int year,month,day;
	private long time;private AlertDialog alertDialog,alertDialog1;Calendar calendar ;DatePicker datePicker;
	private Toolbar toolbar;Runnable refresh;TextViewUndoRedo mTextViewUndoRedo;TimePicker timePicker;
	
	
	@Override
	public void onClick(View p1)
	{switch(p1.getId()){
			case R.id.im1:
				clip = editText1.getText().toString();
				clip=clip.substring(editText1.getSelectionStart(),editText1.getSelectionEnd());
				clibord.setText(clip);
				Toast.makeText(getApplicationContext(),"Copied",Toast.LENGTH_SHORT).show();
				break;
			case R.id.im2:
				clip = editText1.getText().toString();
				clip=clip.substring(editText1.getSelectionStart(),editText1.getSelectionEnd());
				clibord.setText(clip);		
				editText1.getText().replace(editText1.getSelectionStart(),editText1.getSelectionEnd(),"");
				Toast.makeText(getApplicationContext(),"Cut",Toast.LENGTH_SHORT).show();							
				break;
			case R.id.im3:
				String selectedText1 = editText1.getText().toString().substring(editText1.getSelectionStart(), editText1.getSelectionEnd());
				ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
				String selectedText2= clipboard.getPrimaryClip().getItemAt(0).getText().toString();
				
				if(!(selectedText1==null)&&!(selectedText2==null)){
					editText1.getText().replace(editText1.getSelectionStart(),editText1.getSelectionEnd(),selectedText2);}	
					else{
				if(!(selectedText2==null)){
				editText1.getText().insert(editText1.getSelectionStart(),selectedText2);
				Toast.makeText(getApplicationContext(),"Paste"+Toast.LENGTH_SHORT,20).show();}}
				break;
			case R.id.im4:
				editText1.selectAll();
				if (editText1.hasSelection()) {
					im1.setClickable(true);im1.setColorFilter(Color.BLACK);
					im2.setClickable(true);im2.setColorFilter(Color.BLACK);
					handler.postDelayed(r,60);
					// if true, the text in the EditText is selected
				}
				break;		
			case R.id.im5:
			
				mTextViewUndoRedo.undo();
				break;
			case R.id.im6:
				
				mTextViewUndoRedo.redo();
				break;
			case R.id.btnext:
				searchQuery=sedittext.getText().toString().toUpperCase();
				if(first==0){
					first = editText1.getText().toString().toUpperCase().indexOf(searchQuery);
				}else{
					first = editText1.getText().toString().toUpperCase().indexOf(searchQuery,first+searchQuery.length()-1);
				}

				if(!(first<0)){
					last=first-searchQuery.length();
					editText1.requestFocus();
					editText1.setSelection(first);
					
					new Handler().postDelayed(new Runnable() {

							@Override
							public void run() {
								editText1.setSelection(first,first+searchQuery.length());        
								first=searchQuery.length()+first;
								select();
								}
						}, 100);
				}else{
					first=0;
					Toast.makeText(getApplicationContext(),"end",Toast.LENGTH_LONG).show();
				}
				break;
			case R.id.btnprev:
				if(last==0){
					last = editText1.getText().toString().toUpperCase().lastIndexOf(searchQuery.toUpperCase());
				first=last;
					}else{
					last = editText1.getText().toString().toUpperCase().lastIndexOf(searchQuery.toUpperCase(),first-searchQuery.length());}
					if(!(last<0)){
						editText1.requestFocus();
						editText1.setSelection(last);
						first=last;
						new Handler().postDelayed(new Runnable() {
								@Override
								public void run() {
									editText1.setSelection(last,last+searchQuery.length());        
									select();
									}
							}, 100);
					}else{
							last = 0;
							}
				break;
			case R.id.btncancel:
				TransitionManager transition=new TransitionManager();
				transition.beginDelayedTransition(l3,new Slide(Gravity.TOP));
				transition.beginDelayedTransition(l2,new Slide(Gravity.TOP));
				transition.beginDelayedTransition(layout,new AutoTransition());
			//	transition.beginDelayedTransition(ltext,new Slide(Gravity.BOTTOM));
				//ltext.setVisibility(View.VISIBLE);
				l3.setVisibility(View.INVISIBLE);
				hidespan();
				params.setMargins(0,actionBarHeight, 0, 0); 
				layout.setLayoutParams(params);
			//	mTextViewUndoRedo.clearlast();
				l2.setVisibility(View.INVISIBLE);editText1.requestFocus();
				break;
			case R.id.btnx:sedittext.setText("");
				sedittext.requestFocus();InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
				imm.showSoftInput(sedittext, InputMethodManager.SHOW_IMPLICIT);
				break;
			case R.id.btnremplace:
				/*Spannable wordtoSpan =Spannable.Factory.getInstance().newSpannable(editText1.getText().toString());
				wordtoSpan.setSpan(new BackgroundColorSpan(Color.YELLOW), 15, 30, Spannable.SPAN_INCLUSIVE_INCLUSIVE);
				editText1.setText(wordtoSpan);
				mTextViewUndoRedo.clearlast();*/
				if(editText1.hasSelection()){
					if(r2!=0){
						editText1.getText().replace(r1,r2,sedittext1.getText().toString());
						first=first+sedittext1.getText().toString().length()-1;}
				}
				if(first==0){
					first = editText1.getText().toString().toUpperCase().indexOf(searchQuery);

				}else{
					first = editText1.getText().toString().toUpperCase().indexOf(searchQuery,first+searchQuery.length()-1);
				}

				if(!(first<0)){
					last=first-searchQuery.length();
					editText1.requestFocus();
					editText1.setSelection(first);

					new Handler().postDelayed(new Runnable() {

							@Override
							public void run() {
								editText1.setSelection(first,first+searchQuery.length());        
								first=searchQuery.length()+first;
								select();
								}
						}, 100);
					r1=first;r2=first+searchQuery.length();
				}else{
					first=0;r2=0;
					r1=0;
					Toast.makeText(getApplicationContext(),"end",Toast.LENGTH_LONG).show();
				}
				break;
			case R.id.btnremplaceall:
				hidespan();
				final String source = editText1.getText().toString();
				final String target = sedittext.getText().toString();
				final String replacement = sedittext1.getText().toString();
				final String result = Pattern.compile(target, Pattern.LITERAL | Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)  .matcher(source)
					.replaceAll(Matcher.quoteReplacement(replacement));
				editText1.setText(result);
				 enable(0);
				    break;
				case R.id.btnx2:
				sedittext1.setText("");
				sedittext1.requestFocus();InputMethodManager imm1 = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
				imm1.showSoftInput(sedittext, InputMethodManager.SHOW_IMPLICIT);
				
					break;
				case R.id.btnremp:		
					TransitionManager transition1=new TransitionManager();
					transition1.beginDelayedTransition(l3,new Slide(Gravity.TOP));
				transition1.beginDelayedTransition(layout,new AutoTransition());
				l3.setVisibility(View.VISIBLE);
				params.setMargins(0,actionBarHeight*5/2, 0, 0); 
				layout.setLayoutParams(params);
	            sedittext1.requestFocus();
				InputMethodManager imm2 = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
				imm2.showSoftInput(sedittext1, InputMethodManager.SHOW_IMPLICIT);
				layout.setLayoutParams(params);
					break;
				
				}
		// TODO: Implement this method
	}

	
	

	
	 @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layouttext);
		toolbar = (Toolbar) findViewById(R.id.mainToolbar1);
		setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		var=(var)getApplicationContext();
		 var.setHomeResume(false);
		// loadData();
		sedittext1=findViewById(R.id.sEditText1);
        im1=findViewById(R.id.im1);sedittext=findViewById(R.id.sEditText);
		im2=findViewById(R.id.im2);btnext=findViewById(R.id.btnext);l3=findViewById(R.id.l3);
		im3=findViewById(R.id.im3);btnprev=findViewById(R.id.btnprev);
		im4=findViewById(R.id.im4);btncancel=findViewById(R.id.btncancel);btnx=findViewById(R.id.btnx);
		 im5=findViewById(R.id.im5);stextview=findViewById(R.id.sTextView);btnremp=findViewById(R.id.btnremp);btnx2=findViewById(R.id.btnx2);
		Intent v1 = getIntent();
		
		 
		path=v1.getStringExtra("path");
		 filename = v1.getStringExtra("filename");
		 load = v1.getBooleanExtra("load", false);
		 if(savedInstanceState!=null){
			var.setpath(savedInstanceState.getString("path",getFilesDir().toString()+"/Mes notes"));
			filename=(savedInstanceState.getString("filename","Notes(1)"));
		//	Toast.makeText(getApplicationContext(),var.getpath(),Toast.LENGTH_LONG).show();
			}
		 btnx2.setOnClickListener(this);btnremp.setOnClickListener(this);
		btnext.setOnClickListener(this);btnprev.setOnClickListener(this);btncancel.setOnClickListener(this);btnx.setOnClickListener(this);
		im6=findViewById(R.id.im6);im1.setOnClickListener(this);im2.setOnClickListener(this);im3.setOnClickListener(this); im4.setOnClickListener(this); im5.setOnClickListener(this); im6.setOnClickListener(this);  
		btn_remp=findViewById(R.id.btnremplace);btn_remplace_all=findViewById(R.id.btnremplaceall);btn_remp.setOnClickListener(this);btn_remplace_all.setOnClickListener(this);
		editText1=findViewById(R.id.editText1);
		// scroll=findViewById(R.id.row_1HorizontalScrollView);
		// ltext=findViewById(R.id.layouttextLinearLayout);
		 l2=findViewById(R.id.l2);
		/* final View dialogView1 = View.inflate(layouttext.this, R.layout.tdialog, null);
		 alertDialog1 = new AlertDialog.Builder(layouttext.this).create();
		 final View dialogView = View.inflate(layouttext.this, R.layout.ddialog, null);
		 int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
		 boolean isNightMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES;
		 int backgroundColor = isNightMode ? AlertDialog.THEME_DEVICE_DEFAULT_DARK : AlertDialog.THEME_DEVICE_DEFAULT_LIGHT;
		 alertDialog = new AlertDialog.Builder(layouttext.this,backgroundColor).create();
		 datePicker = (DatePicker) dialogView.findViewById(R.id.date_picker);
		 timePicker = (TimePicker) dialogView1.findViewById(R.id.time_picker);
		 calendar = new GregorianCalendar();
		 dialogView.findViewById(R.id.date_set).setOnClickListener(new View.OnClickListener() {					
				 @Override
				 public void onClick(View view) 
				   {	
					        year=datePicker.getYear();
							month=datePicker.getMonth();
							day=datePicker.getDayOfMonth();
				   alertDialog1.show();
					 // TODO: Implement this method
					 alertDialog.dismiss();
				 }});
		 alertDialog.setView(dialogView);
		 dialogView1.findViewById(R.id.time_set).setOnClickListener(new View.OnClickListener() {
		  @Override
		  public void onClick(View view) {									
		  calendar.set(year,month,day,
		  timePicker.getCurrentHour(),
		  timePicker.getCurrentMinute());
		  time = calendar.getTimeInMillis();
		  Toast.makeText(getApplication(),""+new Date(time),Toast.LENGTH_LONG).show();
		  alertDialog1.dismiss();
			  // TODO: Implement this method
		  }});
		  alertDialog1.setView(dialogView1);
		  
		 */
		 
		 
		 
		 
		 
		 clibord=(ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
		 TypedValue tv = new TypedValue();
		 if (getTheme().resolveAttribute(android.R.attr.actionBarSize, tv, true))
		 {
			  actionBarHeight = TypedValue.complexToDimensionPixelSize(tv.data,getResources().getDisplayMetrics());
		 }
		  layout = findViewById(R.id.layouttextRelative);
		  params = (RelativeLayout.LayoutParams)layout.getLayoutParams();
		
		 
		 
		 handler=new Handler() ;
		 r = new Runnable(){

			@Override
			public void run()
			{
				if (editText1.hasSelection()) {
					
					handler.postDelayed(this,60);
					// if true, the text in the EditText is selected
				}else{
					im1.setClickable(false);im1.setColorFilter(Color.LTGRAY);
					im2.setClickable(false);im2.setColorFilter(Color.LTGRAY);
					
					}
				// TODO: Implement this method
			}
		};
		editText1.setOnTouchListener(new OnTouchListener(){

				@Override
				public boolean onTouch(View v, MotionEvent event) {

					if (editText1.hasSelection()) {
						im1.setClickable(true);im1.setColorFilter(Color.BLACK);
						im2.setClickable(true);im2.setColorFilter(Color.BLACK);
						handler.postDelayed(r,60);
						// if true, the text in the EditText is selected
					}
						
						

						return false;
				}
			});
		 stextview.setOnClickListener(new OnClickListener(){

				 @Override
				 public void onClick(View p1)
				 {
					 Toast.makeText(getApplicationContext(),stextview.getText().toString(),Toast.LENGTH_LONG).show();
					 // TODO: Implement this method
				 }
			 });
		 editText1.setOnFocusChangeListener(new OnFocusChangeListener(){

				 @Override
				 public void onFocusChange(View p1, boolean p2)
				 {
					if(p2){
						 im4.setClickable(editText1.isFocused());im4.setColorFilter(Color.BLACK);
						 im3.setClickable(editText1.isFocused());im3.setColorFilter(Color.BLACK);
						 select();
					}else{
						 im4.setClickable(editText1.isFocused());im1.setClickable(editText1.isFocused());
						 im2.setClickable(editText1.isFocused());im3.setClickable(editText1.isFocused());
						 im1.setColorFilter(Color.LTGRAY);im2.setColorFilter(Color.LTGRAY);
						 im3.setColorFilter(Color.LTGRAY);im4.setColorFilter(Color.LTGRAY);
						 
					}
					 // TODO: Implement this method
				 }
			 });
		if(load){
			load();
		}else{
			 editText1.requestFocus();
			 InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
			 imm.showSoftInput(editText1, InputMethodManager.SHOW_IMPLICIT);		 
		}
		 mTextViewUndoRedo = new TextViewUndoRedo(editText1);
		 sedittext1.addTextChangedListener(new TextWatcher(){

				 @Override
				 public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
				 {
					 // TODO: Implement this method
				 }

				 @Override
				 public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
				 {
					 if(!sedittext1.getText().toString().equals("")){
						 btnx2.setVisibility(View.VISIBLE);
					 }else{btnx2.setVisibility(View.INVISIBLE);}
					 
					 
					 replaceQuery=sedittext1.getText().toString().toUpperCase();
					 r1=0;r2=0;
					 btn_remp.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w!=0);
					 btn_remplace_all.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w!=0);
					 // TODO: Implement this method
				 }

				 @Override
				 public void afterTextChanged(Editable p1)
				 {
					 // TODO: Implement this method
				 }
			 });
		 sedittext.addTextChangedListener(new TextWatcher(){

				 @Override
				 public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
				 {
					
					 // TODO: Implement this method
				 }

				 @Override
				 public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
				 {
					 //wordtoSpan =Spannable.Factory.getInstance().newSpannable(editText1.getText().toString());
					if(!sedittext.getText().toString().equals("")){
			//	replaceAll();
					//	 enable(0);
					hidespan();
						 startTask();
				
			//	 ff();
				 }else{
					 hidespan();
					 stextview.setText("0");
					 enable(0);
				 }
					// btn_remplace_all.setEnabled(true);
                              // TODO: Implement this method
				 }

				 @Override
				 public void afterTextChanged(Editable p1)
				 {
					 // TODO: Implement this method
				 }
			 });
		 btnext.setClickable(false);btnext.setColorFilter(Color.LTGRAY);btnprev.setClickable(false);btnprev.setColorFilter(Color.LTGRAY);					 
		im1.setClickable(false);im1.setColorFilter(Color.LTGRAY);
		im2.setClickable(false);im2.setColorFilter(Color.LTGRAY);
		 editText1.addTextChangedListener(new TextWatcher(){

				 @Override
				 public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
				 {
					 // TODO: Implement this method
				 }

				 @Override
				 public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
				 {save=true;
					 // TODO: Implement this method
				 }

				 @Override
				 public void afterTextChanged(Editable p1)
				 {
					 
					
						
					
					  
					 // TODO: Implement this method
				 }
			 });
		 
		 
			 
		/*

To use AIDEUtils, create an instance of it in your activity and then you can use the functions defined in that class

for example, to create a simple toast using AIDEUtils, do this :

AIDEUtils utils = new AIDEUtils(getApplicationContext());
utils.toast("Simple Short Toast");

OR, you can use the following way :

private AIDEUtils utils;
=6

*In onCreate*

utils = new AIDEUtils(getApplicationContext());
utils.toast("Simple Short Toast");

*/
        
    
	/*editText1.setCustomSelectionActionModeCallback(new ActionMode.Callback() {

	public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
		return false;
	}

	public void onDestroyActionMode(ActionMode mode) {
		
	}

	public boolean onCreateActionMode(ActionMode mode, Menu menu) {
		return false;
	}

	public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
		return false;
	}
	});*/
	
	 }

	 @Override
	 public void onSaveInstanceState(Bundle outState)
	 {
		 outState.putString("path",var.getpath());
		 outState.putString("filename",var.getfilename());
	//	 Toast.makeText(getApplicationContext(),"putstring",Toast.LENGTH_LONG).show();
		 // TODO: Implement this method
		 super.onSaveInstanceState(outState);
	 }	
	
	@Override
	public boolean onCreateOptionsMenu(final Menu menu)
	{
		MenuInflater minflate= getMenuInflater();
		minflate.inflate(R.menu.option_1,menu);
		return true;
		// TODO: Implement this method
		
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item)
	{switch (item.getItemId()){
			case R.id.item1:
				save(path,filename);
				//save(var.getfolder(),var.getfilename());
				//var.setRecyclerviewResume(true);
			    break;
			case R.id.item2:
			
			if(checkPermission()){
				Intent i =new Intent(getApplicationContext(),home.class);
				i.putExtra("open",false);
				i.putExtra("load",true);
				i.putExtra("filename",filename);
				startActivity(i);
			}else{
		requestWriteExternalStoragePermission();
		    }
		        break;
			case R.id.item7:
				TransitionManager transition=new TransitionManager();
				transition.beginDelayedTransition(l2,new Slide(Gravity.TOP));
				transition.beginDelayedTransition(layout,new AutoTransition());
			//	transition.beginDelayedTransition(ltext,new Slide(Gravity.BOTTOM));
			//	ltext.setVisibility(View.INVISIBLE);
				sedittext.setText("");l2.setVisibility(View.VISIBLE);			
				params.setMargins(0,actionBarHeight+(actionBarHeight/2), 0, 0); 
				layout.setLayoutParams(params);
			//	layout.setLayoutParams(params);
	            sedittext.requestFocus();
				InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
				imm.showSoftInput(sedittext, InputMethodManager.SHOW_IMPLICIT);
				layout.setLayoutParams(params);
				break;
			
			case R.id.item3:
				editText1.setSelection(editText1.getText().length());
				break;
			case R.id.item4:
				
				break;
			case R.id.item5:
				Intent sendIntent = new Intent();
				sendIntent.setAction(Intent.ACTION_SEND);
				sendIntent.putExtra(Intent.EXTRA_TEXT, editText1.getText().toString());
				sendIntent.setType("text/plain");
				startActivity(sendIntent);
				break;
			case R.id.item8:
				alertDialog.show();			
				break;
				
				
				}
		// TODO: Implement this method
		return super.onOptionsItemSelected(item);
	}

	@Override
	public boolean onSupportNavigateUp()
	{
		if(editText1.getText().toString().equals("")){
			alrtdialog("Save ?");
			
		}else{
		if(save){
			save(path,filename);}
			finish();
		}
	//	var.setRecyclerviewResume(true);
		
		
		// TODO: Implement this method
		return true;
	}

	
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	boolean singleBack = false;
	@Override
	public void onBackPressed() {
		
			if (singleBack) {
			//	save(var.getpath(),var.getfilename(),true);
			finish();
			super.onBackPressed();
				return;
			}
		if(l2.getVisibility()==View.VISIBLE){//ltext.setVisibility(View.VISIBLE);
			TransitionManager transition=new TransitionManager();
			transition.beginDelayedTransition(l3,new Slide(Gravity.TOP));
			transition.beginDelayedTransition(l2,new Slide(Gravity.TOP));
			transition.beginDelayedTransition(layout,new AutoTransition());
		    l2.setVisibility(View.INVISIBLE);editText1.requestFocus();
			hidespan();
			l3.setVisibility(View.INVISIBLE);
			params.setMargins(0,actionBarHeight, 0, 0); 
			layout.setLayoutParams(params);
			}else{

			this.singleBack = true;
			Toast.makeText(this, "Double Back to exit and save", Toast.LENGTH_SHORT).show();
}
			new Handler().postDelayed(new Runnable() {

					@Override
					public void run() {
						singleBack=false;                       
					}
				}, 2000);
		} 
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	private void save(String Path,String FILE_NAME) {
        String text = editText1.getText().toString();
       File f = new File(Path+FILE_NAME);
		FileOutputStream fos = null;
        try {
		    
            fos =new FileOutputStream(f);
			fos.write(text.getBytes());
            Toast.makeText(this, "Saved to " + Path+ FILE_NAME,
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
	
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	private void saveas(String p1,String p2,boolean p3) {
		String text = editText1.getText().toString();
		if(editText1.getText().toString().length()<=45){
			 text1=editText1.getText().toString().substring(0,editText1.getText().toString().length())+"...";
		}else{
		 text1=editText1.getText().toString().substring(0,45)+"...";
}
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
							if(!var.getload()){
							}
							
                        } catch (IOException e) {
							e.printStackTrace();
                        }}else{				
						file.mkdir();
					}
				} else {
					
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


	}
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public  void load() {
        FileInputStream fis = null;

        try {
			File file = new File(path+filename);
			
			fis = new FileInputStream(file);
           // fis = openFileInput(var.getfilename());
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String text;

            while ((text = br.readLine()) != null) {
                sb.append(text).append("\n");
            }

            editText1.setText(sb.toString());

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
    }
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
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
	
	private boolean checkPermission() {
		int result = ContextCompat.checkSelfPermission(layouttext.this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
		if (result == PackageManager.PERMISSION_GRANTED) {
			return true;
		} else {
			return false;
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
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public  void enablehghj(){
		
		new Thread(){
			@Override
			public void run(){
				searchQuery = sedittext.getText().toString().toUpperCase();
				editText1.getText().setSpan(new BackgroundColorSpan(Color.TRANSPARENT), 0, editText1.getText().length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
				first = editText1.getText().toString().toUpperCase().indexOf(searchQuery.toUpperCase());
				if(!(first<0)){w=1;
					editText1.getText().setSpan(new BackgroundColorSpan(Color.parseColor("#72F4EA51")), first, first+searchQuery.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);}else{w=0;}
				
					while(!searchQuery.toUpperCase().equals("")){
					first = editText1.getText().toString().toUpperCase().indexOf(searchQuery,first+searchQuery.length());
					if(!(first<0)){
						
						editText1.getText().setSpan(new BackgroundColorSpan(Color.parseColor("#72F4EA51")), first, first+searchQuery.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
				      //  editText1.getText().toString().rep
					} if(first<0){
						break;}
					w=w+1;
				}
				if(sedittext.getText().toString().toUpperCase().equals("")){
					btnx.setVisibility(View.INVISIBLE);
					btnext.setClickable(false);btnext.setColorFilter(Color.LTGRAY);btnprev.setClickable(false);btnprev.setColorFilter(Color.LTGRAY);					 
					sedittext.setTextColor(Color.BLACK);
					stextview.setText("");}else{
					btnx.setVisibility(View.VISIBLE);
					stextview.setText(String.valueOf( w));
					if(stextview.getText().toString().toUpperCase().equals("0")){sedittext.setTextColor(Color.RED); }else{sedittext.setTextColor(Color.BLACK);}
					if(!(w==0)){
						btnext.setClickable(true);btnext.setColorFilter(Color.BLACK);btnprev.setClickable(true);btnprev.setColorFilter(Color.BLACK);					 
					}else{btnext.setClickable(false);btnext.setColorFilter(Color.LTGRAY);btnprev.setClickable(false);btnprev.setColorFilter(Color.LTGRAY);					 
					}
					first=0;
					last=0;
					btn_remp.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w!=0);
					btn_remplace_all.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w!=0);

				}
				btn_remp.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w!=0);
				btn_remplace_all.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w!=0);
				
			}
		}.run();
			}
			
			
			
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public void hidespan(){
		editText1.getText().setSpan(new BackgroundColorSpan(Color.TRANSPARENT), 0, editText1.getText().length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
	}
	public void select(){
		if (editText1.hasSelection()) {
			im1.setClickable(true);im1.setColorFilter(Color.BLACK);
			im2.setClickable(true);im2.setColorFilter(Color.BLACK);
			handler.postDelayed(r,60);
		}
	}
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	@Override
	protected void onResume()
	{
		if(var.getHomeResume()){
			saveas(var.getPathSaveas(),var.getFilenaleSaveas(),true);
			var.setHomeResume(false);
			//var.setfilename(var.getFilenaleSaveas());var.setpath(var.getPathSaveas());
		var.setRecyclerviewResume(true);
			}
		// TODO: Implement this method
		super.onResume();
	}
	private void alrtdialog(String s1){
		int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
		boolean isNightMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES;
		int backgroundColor = isNightMode ? AlertDialog.THEME_DEVICE_DEFAULT_DARK : AlertDialog.THEME_DEVICE_DEFAULT_LIGHT;
		AlertDialog alertDialog = new AlertDialog.Builder(layouttext.this,backgroundColor).create();
		alertDialog.setTitle(s1);
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
			LinearLayout.LayoutParams.MATCH_PARENT,
			LinearLayout.LayoutParams.MATCH_PARENT);
			alertDialog.setButton(AlertDialog.BUTTON_NEGATIVE, "NO",
			new DialogInterface.OnClickListener() {
				public void onClick(DialogInterface dialog, int which) {
					dialog.dismiss();
					finish();
				}
			});
		alertDialog.setButton(AlertDialog.BUTTON_POSITIVE, "YES", new DialogInterface.OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					save(path,filename);
					finish();
					// TODO: Implement this method
				}
			});alertDialog.show();
	}
	
	
	private void requestWriteExternalStoragePermission() {
		new AlertDialog.Builder(this)
                .setTitle("Inform and request")
                .setMessage("You need to enable permissions")
                .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int RC_PERMISSION_WRITE_EXTERNAL_STORAGE = 0;
						ActivityCompat.requestPermissions(layouttext.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, RC_PERMISSION_WRITE_EXTERNAL_STORAGE);
                    }
                })
                .show();
	
	}
	
	
	
	private void enable(int w1){
	
		if(sedittext.getText().toString().toUpperCase().equals("")){
			btnx.setVisibility(View.INVISIBLE);
			btnext.setClickable(false);btnext.setColorFilter(Color.LTGRAY);btnprev.setClickable(false);btnprev.setColorFilter(Color.LTGRAY);					 
			sedittext.setTextColor(Color.BLACK);
			stextview.setText("");}else{
			btnx.setVisibility(View.VISIBLE);
			if(stextview.getText().toString().toUpperCase().equals("0")){sedittext.setTextColor(Color.RED); }else{sedittext.setTextColor(Color.BLACK);}
			if(!(w1==0)){
				btnext.setClickable(true);btnext.setColorFilter(Color.BLACK);btnprev.setClickable(true);btnprev.setColorFilter(Color.BLACK);					 
			}else{btnext.setClickable(false);btnext.setColorFilter(Color.LTGRAY);btnprev.setClickable(false);btnprev.setColorFilter(Color.LTGRAY);					 
			}
			first=0;
			last=0;
			btn_remp.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w1!=0);
			btn_remplace_all.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w1!=0);

		}
		btn_remp.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w1!=0);
		btn_remplace_all.setEnabled(!sedittext1.getText().toString().equals("")&&!sedittext.getText().toString().equals("")&&w1!=0);
		
		
	}
	private String snp(int start,int end){
		String s =editText1.getText().toString().substring(start,end);
	
		return s;			
	}
	private SpannableString spannable(int start,int end,String span){
		
		SpannableString sb =new SpannableString(span);
		sb.setSpan(new BackgroundColorSpan(Color.parseColor("#72F4EA51")), 0, span.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
		return sb;
	}
	private void ff(){
		int first1=0,first = -1,last = 0;String search = sedittext.getText().toString();
	//	SpannableStringBuilder sp =new SpannableStringBuilder();
		while(first1>=0){
			first1 = editText1.getText().toString().toUpperCase().indexOf(search.toUpperCase(),first1+search.length());
			if(first==-1){
			first=first1;
			last=first1+search.length();
				Log.d("first",""+first);
			}  else{
			if(first1==last){
				last=first1+search.length();
				Log.d("SPAN+++",""+first+"//"+last);
			}else{
				editText1.getText().setSpan(new BackgroundColorSpan(Color.parseColor("#72F4EA51")), first, last, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
		        first=-1;
				Log.d("SPAN",""+first+"//"+last);
				}}
		/*	if(!(first1<0)){
				sp.append(snp(end,first1));
				sp.append(spannable(first1,first1 +searchQuery.length()));
				editText1.getText().setSpan(new BackgroundColorSpan(Color.parseColor("#72F4EA51")), first1, first1+search.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
				  editText1.getText().toString().rep
			}*/
			

		/*	if(w2==500){
			 try
			 {
			 Thread.sleep(1000);
			 }
			 catch (InterruptedException e)
			 {}
			 w2 = 0;}*/
		}
	}
	
	
	
		
	public void replaceAllk() {
		final String source = editText1.getText().toString();
		final String target = sedittext.getText().toString();
		final String replacement = sedittext1.getText().toString();
		final Matcher result = Pattern.compile(target, Pattern.LITERAL | Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE).matcher(source);
		
		Toast.makeText(getApplicationContext(),""+result,Toast.LENGTH_LONG).show();
		
    }
	
	public void span(){
		SpannableStringBuilder source =new SpannableStringBuilder( editText1.getText().toString());
		String target =sedittext.getText().toString();
		Pattern pattern = Pattern.compile(target, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
		Matcher matcher = pattern.matcher(source.toString());
		int count=0;
		while (matcher.find()) {
			final int startIndex = matcher.start();
			final int endIndex = matcher.end();
			source.setSpan(new BackgroundColorSpan(Color.parseColor("#72F4EA51")), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			count++;
		}
		stextview.setText(String.valueOf(count));
		enable(count);
		editText1.setText(source);
		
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
				span();
				// Do your work here
			}
		};

		// Schedule the task to run two seconds later
		handler1.postDelayed(task, 1000);
	}
	
	
	
	
	
	}
