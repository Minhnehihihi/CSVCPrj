/**
 * 
 */
package iuh.fit.khmt;
/**
 * @description:  
 * @author:      Trần Quang Minh
 * @version:     1.0
 * @created:     Sep 18, 2025 11:12:45 AM
 */

public class TestCSVC {
	public static void main(String[] args) {
			Ban ban = new Ban("B001", ChatLieu.GO, KichCo.LON, 4, 1.2, 2.0);

	        Ghe ghe1 = new Ghe("G001", ChatLieu.NHUA, KichCo.VUA, 4, true);
	        Ghe ghe2 = new Ghe("G002", ChatLieu.KIMLOAI, KichCo.NHO, 3, false);

	        System.out.println(ban);
	        System.out.println(ghe1);
	        System.out.println(ghe2);
	    }
	

}

