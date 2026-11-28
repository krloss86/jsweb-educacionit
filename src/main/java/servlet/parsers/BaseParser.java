package servlet.parsers;

import java.io.InputStream;

public class BaseParser {
	private InputStream inputStream;
	
	public void setInputStream(InputStream is) {
		if(is == null) {
			throw new RuntimeException("CSV IS IS NULL");
		}
		this.inputStream = is;
	}
	
	public InputStream getInputStream() {
		return this.inputStream;
	}
}
