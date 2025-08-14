package extraa;

public class DynamicXpath {

	public static void main(String[] args) {
		String cname = "demo";//data get from Excel
		
		String dyXpath = "//td[text()='" + cname + "']";
		System.out.println(dyXpath);
				

	}

}
