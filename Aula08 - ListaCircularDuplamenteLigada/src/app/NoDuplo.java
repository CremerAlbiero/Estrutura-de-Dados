package app;


public class NoDuplo {
	Object info;
	protected NoDuplo anterior, proximo;
	
	public NoDuplo (NoDuplo anterior, NoDuplo prox, Object info) {
		this.info = info;
		this.anterior = anterior;
		this.proximo = prox;
	}
	
	public Object getInfo() {
		return info;
	}
	
	//utilizado em addNo().
	public NoDuplo getProximo() {
		return proximo;
	}
	
	public NoDuplo getAnterior() {
		return anterior;
	}
	
	public void setAnterior(NoDuplo anteriorNo) {
		this.anterior = anteriorNo;
	}
	
	public void setProximo(NoDuplo proximoNo) {
		this.proximo = proximoNo;
	}
	
	
	public void setInfo(Object info) {
		this.info = info;
	}


}
