package in.co.rays.encapsulation;

public class TestOnlineExam {

	public static void main(String[] args) {
		OnlineExam oe = new OnlineExam();

		oe.setExamId(10);
		oe.setSubject("Accounts");
		oe.setTotalQuestions(10);
		oe.setDuration(60);
		oe.setTotalMarks(20);

		System.out.println(oe.getExamId());
		System.out.println(oe.getSubject());
		System.out.println(oe.getTotalQuestions());
		System.out.println(oe.getDuration());
		System.out.println(oe.getTotalMarks());
	}

}
