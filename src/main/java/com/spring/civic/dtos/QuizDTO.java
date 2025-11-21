package com.spring.civic.dtos;

public class QuizDTO {
	private int qid;
	private String quetion;
	private String option1;
	private String option2;
	private String option3; 
	private String rightanswer;
	
	public QuizDTO() {

	}

	

	public String getRightanswer() {
		return rightanswer;
	}


	public void setRightanswer(String rightanswer) {
		this.rightanswer = rightanswer;
	}



	public int getQid() {
		return qid;
	}

	public void setQid(int qid) {
		this.qid = qid;
	}

	public String getQuetion() {
		return quetion;
	}

	public void setQuetion(String quetion) {
		this.quetion = quetion;
	}

	public String getOption1() {
		return option1;
	}

	public void setOption1(String option1) {
		this.option1 = option1;
	}

	public String getOption2() {
		return option2;
	}

	public void setOption2(String option2) {
		this.option2 = option2;
	}

	public String getOption3() {
		return option3;
	}

	public void setOption3(String option3) {
		this.option3 = option3;
	}

	public QuizDTO(int qid, String quetion, String option1, String option2, String option3, String rightanswer) {
		super();
		this.qid = qid;
		this.quetion = quetion;
		this.option1 = option1;
		this.option2 = option2;
		this.option3 = option3;
		this.rightanswer = rightanswer;
	}

	
}
