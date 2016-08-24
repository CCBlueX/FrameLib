/**
 * 
 */
package net.ccbluex.framelib.message;

/**
 * @author Izuna
 *
 */
public class TextReplacement {

	private String key;
	private String output;
	
	/**
	 * 
	 */
	public TextReplacement(String key, String output) {
		this.key = key;
		this.output = output;
	}
	
	/**
	 * @return the key
	 */
	public String getKey() {
		return key;
	}
	
	/**
	 * @return the output
	 */
	public String getOutput() {
		return output;
	}
}