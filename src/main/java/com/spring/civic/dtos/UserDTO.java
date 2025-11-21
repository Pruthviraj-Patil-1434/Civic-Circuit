package com.spring.civic.dtos;

public class UserDTO {
	private String fullname;
	private String email;
	private String password;
	private int gamesCompleted;
	private int factor;
	private int attempted;
	public int getAttempted() {
		return attempted;
	}

	public void setAttempted(int attempted) {
		this.attempted = attempted;
	}

	public int getFactor() {
		return factor;
	}

	public void setFactor(int factor) {
		this.factor = factor;
	}

	private float accuracyRate;
	private float learningTime;
	private int streaks;

	public UserDTO() {
	}

	public UserDTO(String fullname, String email, String password, int gamesCompleted, float accuracyRate,
			float learningTime, int streaks) {
		super();
		this.fullname = fullname;
		this.email = email;
		this.password = password;
		this.gamesCompleted = gamesCompleted;
		this.accuracyRate = accuracyRate;
		this.learningTime = learningTime;
		this.streaks = streaks;
	}

	public int getGamesCompleted() {
		return gamesCompleted;
	}

	public void setGamesCompleted(int gamesCompleted) {
		this.gamesCompleted = gamesCompleted;
	}

	public float getAccuracyRate() {
		return accuracyRate;
	}

	public void setAccuracyRate(float accuracyRate) {
		this.accuracyRate = accuracyRate;
	}

	public float getLearningTime() {
		return learningTime;
	}

	public void setLearningTime(float learningTime) {
		this.learningTime = learningTime;
	}

	public int getStreaks() {
		return streaks;
	}

	public void setStreaks(int streaks) {
		this.streaks = streaks;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "UserDTO [fullname=" + fullname + ", email=" + email + ", password=" + password + ", gamesCompleted="
				+ gamesCompleted + ", accuracyRate=" + accuracyRate + ", learningTime=" + learningTime + ", streaks="
				+ streaks + "]";
	}

}
