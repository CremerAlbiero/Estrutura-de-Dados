package entities;

public class NoDuplo {
	Object info;
	private NoDuplo anteriorNo;
	private NoDuplo proximoNo;
	
	public NoDuplo (Object info, NoDuplo proxNo, NoDuplo anteriorNo) {
		this.info = info;
		this.anteriorNo = anteriorNo;
		this.proximoNo = proxNo;
	}
	
	public Object getInfo() {
		return info;
	}
	
	//utilizado em addNo().
	public NoDuplo getProximo() {
		return proximoNo;
	}
	
	public NoDuplo getAnterior() {
		return anteriorNo;
	}
	
	public void setAnterior(NoDuplo anteriorNo) {
		this.anteriorNo = anteriorNo;
	}
	
	public void setProximo(NoDuplo proximoNo) {
		this.proximoNo = proximoNo;
	}
	
	
	public void setInfo(Object info) {
		this.info = info;
	}

}
