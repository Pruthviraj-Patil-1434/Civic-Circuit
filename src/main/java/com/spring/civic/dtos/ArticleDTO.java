package com.spring.civic.dtos;


public class ArticleDTO {
    private String aTitle;
    private int aNumber;
    private String aDesc;
    private int lexiconId;
    
    
	public String getaTitle() {
		return aTitle;
	}
	public void setaTitle(String aTitle) {
		this.aTitle = aTitle;
	}
	public int getaNumber() {
		return aNumber;
	}
	public void setaNumber(int aNumber) {
		this.aNumber = aNumber;
	}
	public String getaDesc() {
		return aDesc;
	}
	public void setaDesc(String aDesc) {
		this.aDesc = aDesc;
	}
	public int getLexiconId() {
		return lexiconId;
	}
	public void setLexiconId(int lexiconId) {
		this.lexiconId = lexiconId;
	}
	
	
	@Override
	public String toString() {
		return "ArticleDTO [aTitle=" + aTitle + ", aNumber=" + aNumber + ", aDesc=" + aDesc + ", lexiconId=" + lexiconId
				+ "]";
	}
    
    
    
}