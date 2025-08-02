package smsprj.sms;

public class Student 
{
	private int stdId;

	private String stdName;

	private String stdUsn;

	private int stdSem;

	private String stdEmain;

	private long stdContact;

	private Dept stdDept;

	public Student(int stdId, String stdName, String stdUsn, int stdSem, String stdEmain, long stdContact,

			Dept stdDept) {

		super();

		this.stdId = stdId;

		this.stdName = stdName;

		this.stdUsn = stdUsn;

		this.stdSem = stdSem;

		this.stdEmain = stdEmain;

		this.stdContact = stdContact;

		this.stdDept = stdDept;

	}

	@Override

	public String toString() {

		return "Student [stdId=" + stdId + ", stdName=" + stdName + ", stdUsn=" + stdUsn + ", stdSem=" + stdSem

				+ ", stdEmain=" + stdEmain + ", stdContact=" + stdContact + ", stdDept=" + stdDept + "]";

	}

	public int getStdId() {

		return stdId;

	}

	public String getStdName() {

		return stdName;

	}

	public String getStdUsn() {

		return stdUsn;

	}

	public int getStdSem() {

		return stdSem;

	}

	public String getStdEmain() {

		return stdEmain;

	}

	public long getStdContact() {

		return stdContact;

	}

	public Dept getStdDept() {

		return stdDept;

	}

	

	

	

	

}

