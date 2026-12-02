package day10Task;

public class Student {

	 	private int sid;
	    private String sname;
	    private String course;
	    private Double marks;
	    
	    
		public Student() {
			
		}


		public int getSid() {
			return sid;
		}


		public void setSid(int sid) {
			this.sid = sid;
		}


		public String getSname() {
			return sname;
		}


		public void setSname(String sname) {
			this.sname = sname;
		}


		public String getCourse() {
			return course;
		}


		public void setCourse(String course) {
			this.course = course;
		}


		public Double getMarks() {
			return marks;
		}


		public void setMarks(Double marks) {
			this.marks = marks;
		}


		@Override
		public String toString() {
			return "Student [sid=" + sid + ", sname=" + sname + ", course=" + course + ", marks=" + marks + "]";
		}
		
}
