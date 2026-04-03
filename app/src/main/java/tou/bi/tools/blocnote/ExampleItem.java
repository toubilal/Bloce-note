package tou.bi.tools.blocnote;

public class ExampleItem {
    
    private String mText1;
    private String mText2;
	private String mText3;
	private String mText4;
	private boolean mAlarm;
	private String mAlarm1;

    public ExampleItem(String text1, String text2,String Text3,String Text4,boolean alarm,String alarm1) {
        mText1 = text1;
        mText2 = text2;
		mText3 = Text3;
		mText4 = Text4;
		mAlarm = alarm;
		mAlarm1 = alarm1;
    }

    public void changeText1(String text) {
        mText1 = text;
    }
    public String getpath() {
        return mText1;
    }

    public String getfilename() {
        return mText2;
    }
	public String getText3() {
        return mText3;
    }
	public String getText4() {
        return mText4;
    }
	public boolean getAlarm() {
        return mAlarm;
    }
	public String getAlarm1() {
        return mAlarm1;
    }
	
	
}
