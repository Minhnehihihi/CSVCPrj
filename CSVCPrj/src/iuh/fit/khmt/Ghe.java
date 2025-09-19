package iuh.fit.khmt;
/**
 * @description:  
 * @author:      Trần Quang Minh
 * @version:     1.0
 * @created:     Sep 18, 2025 11:02:07 AM
 */

class Ghe extends CoSoVatChat {
	private boolean coTuaGhe;

	/**
	 * @param ma
	 * @param chatLieu
	 * @param kichCo
	 * @param soChan
	 * @param coTuaLung
	 */
	public Ghe(String ma, iuh.fit.khmt.ChatLieu chatLieu, iuh.fit.khmt.KichCo kichCo, int soChan, boolean coTuaGhe) {
		super(ma, chatLieu, kichCo, soChan);
		this.coTuaGhe = coTuaGhe;
	}

	@Override
	public double CanNang() {
		// TODO Auto-generated method stub
		double nangNangCuaTuaGhe = coTuaGhe ? 20 : 0;
		return soChan*10 + nangNangCuaTuaGhe;
	}
	

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return String.format("Ghế [Mã: %5s, Chất liệu: %8s, Kích cỡ: %5s, Số chân: %2d, Có tựa ghế: %5s, Cân nặng: %.2f kg]", 
				getMa(), getChatLieu(), getKichCo(), soChan, coTuaGhe, CanNang());
	}
}
