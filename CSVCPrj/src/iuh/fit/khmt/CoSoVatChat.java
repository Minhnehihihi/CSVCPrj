package iuh.fit.khmt;
/**
 * @description:  
 * @author:      Trần Quang Minh
 * @version:     1.0
 * @created:     Sep 18, 2025 10:19:46 AM
 */

abstract class CoSoVatChat {
	private String ma;
	private ChatLieu ChatLieu;
	private KichCo KichCo;
	protected int soChan;
	
	public CoSoVatChat(String ma, iuh.fit.khmt.ChatLieu chatLieu, iuh.fit.khmt.KichCo kichCo, int soChan) {
		setMa(ma);
		setChatLieu(chatLieu);
		setKichCo(kichCo);
		setSoChan(soChan);
	}

	/**
	 * @return the ma
	 */
	public String getMa() {
		return ma;
	}

	/**
	 * @param ma the ma to set
	 */
	public void setMa(String ma) {
		if (ma == null || ma.isEmpty()) {
			throw new IllegalArgumentException("Mã không được phép rỗng !!");
		}
		this.ma = ma;
	}

	/**
	 * @return the chatLieu
	 */
	public ChatLieu getChatLieu() {
		return ChatLieu;
	}

	/**
	 * @param chatLieu the chatLieu to set
	 */
	public void setChatLieu(ChatLieu chatLieu) {
		if (chatLieu == null) {
			throw new IllegalArgumentException("Chất Liệu không hợp lệ !!");
		}
		ChatLieu = chatLieu;
	}

	/**
	 * @return the kichCo
	 */
	public KichCo getKichCo() {
		return KichCo;
	}

	/**
	 * @param kichCo the kichCo to set
	 */
	public void setKichCo(KichCo kichCo) {
		if (kichCo == null) {
			throw new IllegalArgumentException("Kích cỡ không hợp lệ !!");
		}
		KichCo = kichCo;
	}

	/**
	 * @return the soChan
	 */
	public int getSoChan() {
		return soChan;
	}

	/**
	 * @param soChan the soChan to set
	 */
	public void setSoChan(int soChan) {
		if (soChan <= 0) {
			throw new IllegalArgumentException("Số chân phải lớn hơn 0!!");
		}
		this.soChan = soChan;
	}
	
	public abstract double CanNang();
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return String.format("Mã: %5s, Chất liệu: %8s, Kích cỡ: %5s, Số chân: %2d", ma, ChatLieu, KichCo, soChan);
	}
	
	

}
