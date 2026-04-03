package tou.bi.tools.blocnote;
import java.io.*;
import android.widget.*;
import android.content.*;

public class load
{ 
/*private String filename,path;private Context context;
	
	load(String filename,String path,Context context){
		this.filename=filename;this.path=path;this.context=context;
	}*/
	
	public boolean fileExists( String filenames ) {    
		File file = new File(filenames);
		boolean s=true;
		if(file.exists()){
			s=true;
		}else{
			s=false;
		}
		return s;
	}
	
	public  String load(String path) {
        FileInputStream fis = null;

        try {
			File file = new File(path);
			
			fis = new FileInputStream(file);
			// fis = openFileInput(var.getfilename());
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String text;

            while ((text = br.readLine()) != null) {
                sb.append(text).append("\n");
            }
return sb.toString();
     //        editText1.setText(sb.toString());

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
		return null;
	}
}
