package tou.bi.tools.blocnote;
import java.util.*;
import java.io.*;

public class sortList
{
	private ArrayList<String> sortBymodifie(ArrayList<String> aa){
		
		// Create a new ArrayList of File objects
		ArrayList<File> files = new ArrayList<File>();
// Convert the ArrayList of file paths to an ArrayList of File objects
		for (String path : aa) {
			File file = new File(path);
			files.add(file);
		}
// Sort the ArrayList of File objects by last modified time
		Collections.sort(files, new Comparator<File>() {
				public int compare(File f1, File f2) {
					return Long.compare(f2.lastModified(), f1.lastModified());
				}
			});
// Convert the sorted ArrayList of File objects back to an ArrayList of file paths
		ArrayList<String> sortedPaths = new ArrayList<String>();
		for (File file : files) {
			sortedPaths.add(file.getAbsolutePath());
		}
		return sortedPaths;
	}
	private ArrayList<String> sortBysize(ArrayList<String> aa){

		// Create a new ArrayList of File objects
		ArrayList<File> files = new ArrayList<File>();

// Convert the ArrayList of file paths to an ArrayList of File objects
		for (String path : aa) {
			File file = new File(path);
			files.add(file);
		}

// Sort the ArrayList of File objects by size
		Collections.sort(files, new Comparator<File>() {
				public int compare(File f1, File f2) {
					return Long.compare(f2.length(), f1.length());
				}
			});

// Convert the sorted ArrayList of File objects back to an ArrayList of file paths
		ArrayList<String> sortedPaths = new ArrayList<String>();
		for (File file : files) {
			sortedPaths.add(file.getAbsolutePath());
		}

		return sortedPaths;
	}
	private ArrayList<String> sortByname(ArrayList<String> aa){
		// Create a new ArrayList of File objects
		ArrayList<File> files = new ArrayList<File>();

// Convert the ArrayList of file paths to an ArrayList of File objects
		for (String path : aa) {
			File file = new File(path);
			files.add(file);
		}

// Sort the ArrayList of File objects by name
		Collections.sort(files, new Comparator<File>() {
				public int compare(File f1, File f2) {
					return f1.getName().toLowerCase().compareTo(f2.getName().toLowerCase());
				}
			});

// Convert the sorted ArrayList of File objects back to an ArrayList of file paths
		ArrayList<String> sortedPaths = new ArrayList<String>();
		for (File file : files) {
			sortedPaths.add(file.getAbsolutePath());
		}
		return sortedPaths;

	}
	
	private ArrayList<String> sortBytype(ArrayList<String> aa){
		
		// Create a new ArrayList of File objects
		ArrayList<File> files = new ArrayList<File>();

// Convert the ArrayList of file paths to an ArrayList of File objects
		for (String path : aa) {
			File file = new File(path);
			files.add(file);
		}

// Sort the ArrayList of File objects by file type
		Collections.sort(files, new Comparator<File>() {
				public int compare(File f1, File f2) {
					String fileType1 = getFileType(f1);
					String fileType2 = getFileType(f2);
					return fileType1.compareTo(fileType2);
				}

				private String getFileType(File file) {
					String fileName = file.getName();
					int lastDotIndex = fileName.lastIndexOf('.');
					if (lastDotIndex == -1) {
						return "";
					} else {
						return fileName.substring(lastDotIndex + 1);
					}
				}
			});

// Convert the sorted ArrayList of File objects back to an ArrayList of file paths
		ArrayList<String> sortedPaths = new ArrayList<String>();
		for (File file : files) {
			sortedPaths.add(file.getAbsolutePath());
		}
		
		return sortedPaths;
	}
	////****************//////////////********///////***///////////////****************//////////////********///////***///////////
	////****************//////////////********///////***///////////////****************//////////////********///////***///////////
	////****************//////////////********///////***///////////////****************//////////////********///////***///////////
	////****************//////////////********///////***///////////////****************//////////////********///////***///////////
	////****************//////////////********///////***///////////////****************//////////////********///////***///////////
	public ArrayList<String> sortSize(ArrayList<String> list){
		ArrayList<String> filesDerectory = new ArrayList<>();
		ArrayList<String> files = new ArrayList<>();
		for (String path : list) {
			File file = new File(path);
			if(file.isDirectory()){
				filesDerectory.add(file.getAbsolutePath());
			}else{
			files.add(file.getAbsolutePath());
			}
		}
		ArrayList<String> sortedPathsDerectory = sortBysize(filesDerectory);
		ArrayList<String> sortedPaths = sortBysize(files);
		 sortedPathsDerectory.addAll(sortedPaths);
		 return sortedPathsDerectory;
	}
	
	public ArrayList<String> sortModifie(ArrayList<String> list){
		ArrayList<String> filesDerectory = new ArrayList<>();
		ArrayList<String> files = new ArrayList<>();
		for (String path : list) {
			File file = new File(path);
			if(file.isDirectory()){
				filesDerectory.add(file.getAbsolutePath());
			}else{
				files.add(file.getAbsolutePath());
			}
		}
		ArrayList<String> sortedPathsDerectory = sortBymodifie(filesDerectory);
		ArrayList<String> sortedPaths = sortBymodifie(files);
		sortedPathsDerectory.addAll(sortedPaths);
		return sortedPathsDerectory;
	}
	
	public ArrayList<String> sortName(ArrayList<String> list){
		ArrayList<String> filesDerectory = new ArrayList<>();
		ArrayList<String> files = new ArrayList<>();
		for (String path : list) {
			File file = new File(path);
			if(file.isDirectory()){
				filesDerectory.add(file.getAbsolutePath());
			}else{
				files.add(file.getAbsolutePath());
			}
		}
		ArrayList<String> sortedPathsDerectory = sortByname(filesDerectory);
		ArrayList<String> sortedPaths = sortByname(files);
		sortedPathsDerectory.addAll(sortedPaths);
		return sortedPathsDerectory;
	}
	public ArrayList<String> sortType(ArrayList<String> list){
		ArrayList<String> filesDerectory = new ArrayList<>();
		ArrayList<String> files = new ArrayList<>();
		for (String path : list) {
			File file = new File(path);
			if(file.isDirectory()){
				filesDerectory.add(file.getAbsolutePath());
			}else{
				files.add(file.getAbsolutePath());
			}
		}
		ArrayList<String> sortedPathsDerectory = sortByname(filesDerectory);
		ArrayList<String> sortedPathsname=sortByname(files);
		ArrayList<String> sortedPaths = sortBytype(sortedPathsname);
		sortedPathsDerectory.addAll(sortedPaths);
		return sortedPathsDerectory;
	}
	
}
