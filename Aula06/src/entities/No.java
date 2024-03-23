package entities;

public class No {
	Object info;
	private No proximoNo;
	
	public No (Object info, No proxNo) {
		this.info = info;
		this.proximoNo = proxNo;
	}
	
	public Object getInfo() {
		return info;
	}
	
	//utilizado em addNo().
	public No getProximoNo() {
		return proximoNo;
	}
	
	public void setProximoNo(No proximoNo) {
		this.proximoNo = proximoNo;
	}
	
	
	public void setInfo(Object info) {
		this.info = info;
	}
	
}

