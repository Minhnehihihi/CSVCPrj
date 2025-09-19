package iuh.fit.khmt;
/**
 * @description:  
 * @author:      Trần Quang Minh
 * @version:     1.0
 * @created:     Sep 18, 2025 10:48:09 AM
 */

class Ban extends CoSoVatChat{
	private double doDai;
	private double doRong;
	/**
	 * @param ma
	 * @param chatLieu
	 * @param kichCo
	 * @param soChan
	 * @param doDai
	 * @param doRong
	 */
	public Ban(String ma, iuh.fit.khmt.ChatLieu chatLieu, iuh.fit.khmt.KichCo kichCo, int soChan, double doDai,
			double doRong) {
		super(ma, chatLieu, kichCo, soChan);
		this.doDai = doDai;
		this.doRong = doRong;
	}
	@Override
	public double CanNang() {
		// TODO Auto-generated method stub
		return soChan * 10 + doRong * doDai * 10;
		
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return String.format("Bàn [Mã: %5s, Chất liệu: %8s, Kích cỡ: %5s, Số chân: %2d, Độ dài: %.2f, Độ rộng: %.2f, Cân nặng: %.2f kg]", 
				getMa(), getChatLieu(), getKichCo(), soChan, doDai, doRong, CanNang());
	}

	
}