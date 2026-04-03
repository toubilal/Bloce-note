package tou.bi.tools.blocnote;
import android.app.*;

import java.util.*;
import java.io.*;
import android.content.*;
import android.widget.*;

public class var extends Application
{
	private String text;
	private String path;
	private String filename;
	private String folder;
	private boolean load;
	private boolean open;
	private boolean homeresume;
	private boolean recyclerviewResume;
	private String filenamesaveas;
	private String pathsaveas;
	//private ArrayList<String> nav;
	public String getetext(){
		return text;
	}
	public void setetext(String text){
		this.text = text;
	}
	
	public String getpath(){
		return path;
	}
	public void setpath(String path){
		this.path = path;
	}
	
	public String getfilename(){
		return filename;
	}
	public void setfilename(String filename){
		this.filename = filename;
	}
	public String getfolder(){
		return folder;
	}
	public void setfolder(String folder){
		this.folder = folder;
	}
	public boolean getopen(){
		return open;
	}
	public void setopen(boolean open){
		this.open = open;
	}
	public boolean getload(){
		return load;
	}
	public void setload(boolean load){
		this.load = load;
	}
	public String getFilenaleSaveas(){
		return filenamesaveas;
	}
	public void setFilenaleSaveas(String filenalesaveas){
		this.filenamesaveas = filenalesaveas;
	}
	public String getPathSaveas(){
		return pathsaveas;
	}
	public void setPathSaveas(String pathsaveas){
		this.pathsaveas = pathsaveas;
	}
	public boolean getHomeResume(){
		return homeresume;
	}
	public void setHomeResume(boolean homeresume){
		this.homeresume = homeresume;
	}
	public boolean getRecyclerviewResume(){
		return recyclerviewResume;
	}
	public void setRecyclerviewResume(boolean recyclerviewResume){
		this.recyclerviewResume = recyclerviewResume;
	}
	
	
	/* 
	nnn  
	
	/
	
	/
	
	
	/
	
	
	
	
	/
	
	
	                                   */
	
	
	public void reName(String Path ,String newPath ){
		File file=new File(path);
		File newFile=new File(newPath);
		file.renameTo(newFile);
	}
}
