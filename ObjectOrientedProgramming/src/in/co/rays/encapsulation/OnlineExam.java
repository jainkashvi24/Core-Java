package in.co.rays.encapsulation;

public class OnlineExam {

	private int examId;
	private String subject;
	private int totalQuestions;
	private int duration;
	private int totalMarks;

	public void setExamId(int examId) {
		this.examId = examId;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	public void setTotalQuestions(int totalQuestions) {
		this.totalQuestions=totalQuestions;
	}

	public void setDuration(int duration) {
		this.duration=duration;
	}
	
	public void setTotalMarks(int totalMarks) {
		this.totalMarks=totalMarks;
	}
	
	public int getExamId() {
		return examId;
	}
	
	public String getSubject() {
		return subject;
	}
	
	public int getTotalQuestions() {
		return totalQuestions;
	}
	
	public int getDuration() {
		return duration;
	}
	
	public int getTotalMarks() {
		return totalMarks;
	}
}
