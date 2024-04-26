package estrutura;

public class No {
	private Object info;
	private No proximo;
	
	public No(Object info) {
		this.info = info;
		this.proximo = null;
	}

	public No getProximo() {
		return proximo;
	}

	public void setProximo(No proximo) {
		this.proximo = proximo;
	}
	
	public Object getInfo() {
		return info;
	}

	public void setInfo(Object info) {
		this.info = info;
	}

}
