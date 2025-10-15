public class Plot{
private String id;
private PlotType type;
private double area;
private double price;
private boolean Available;
   Plot (String id, PlotType type){
			setType(type);
			setId(id);
   }
   public void setId(String id){
	   this.id=id;
   }
    public void setType(PlotType type){
	   this.id=id;
   }
   public void setPrice(PlotType type){
	   if(type==PlotType.RES_5_MARLA){
		   this.price=4000000;
	   }
	   else if(type==PlotType.RES_10_MARLA){
		   this.price=7500000 ;
	   }
	   else if(type==PlotType.RES_1_KANAL){
		   this.price=14000000  ;
	   }
	   else if(type==PlotType.COMM_SHOP){
		   this.price=3000000  ;
	   }
	   else if(type==PlotType.COMM_OFFICE ){
		   this.price=5000000  ;
	   }
	   else if(type==PlotType.PARKING){
		   this.price=200000;
	   }
	   else{
		   System.out.println("Invalid Type of Plot");
	   }
   }
	   public boolean isAvailable(){
		   return Available;
	   }
	   public boolean bookPlot(){
		   if(isAvailable()){
			   Available=false;
			   return true;
		   }
		   return false;
	   }
	   public boolean cancelPlot(){
		   if(!isAvailable()){
			   Available=true;
			   return true;
		   }
		   return false;
	   }
	   @Override
	   public String toString(){
		   return String.format("%10s %20s %0.025f %20b ",id,type,price,Available);
	   }
}
			   