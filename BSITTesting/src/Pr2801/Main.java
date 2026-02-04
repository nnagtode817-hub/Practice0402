package Pr2801;

	public class Main extends BaseClass {
		
		//constructor
		
		public Main() {
			
			super("chrome");
			}
			
		//first method with class name Locator
		public void searchCloths()  {
			
			// search cloth
			
			Driver.findElement(searchBox).sendKeys("cloths");
			//Driver.findElement(searchButton).click();
			
		}
			
		public static void main(String[] args) {
			Main m = new Main();
			m.searchCloths();
		

		}

	}
