package com.spring.civic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserDetails {

	@Id
	private String email;
	private String fullname;
	private String password;
	private int gamesCompleted;
	private float accuracyRate;
	private int factor;
	private float learningTime;
	private int streaks;
	private int attempted;
	
	public int getTotalquiz() {
		return attempted;
	}

	public int getAttempted() {
		return attempted;
	}

	public void setAttempted(int attempted) {
		this.attempted = attempted;
	}

	public void setTotalquiz(int totalquiz) {
		this.attempted = totalquiz;
	}

	public int getFactor() {
		return factor;
	}

	public void setFactor(int factor) {
		this.factor = factor;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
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

	@Override
	public String toString() {
		return "UserDetails [email=" + email + ", fullname=" + fullname + ", password=" + password + ", gamesCompleted="
				+ gamesCompleted + ", accuracyRate=" + accuracyRate + ", learningTime=" + learningTime + ", streaks="
				+ streaks + "]";
	}

}
