import java.beans.Transient;
import org.junit.*;
public class addTest{
    @Test 
    public void testt1forAdd(){
        add add_var=new add();
        Assert.assertEquals(7,add_var.addNumbers(4,3));
        Assert.assertEquals(-7,add_var.addNumbers(-4,-3));
        Assert.assertEquals(201,add_var.addNumbers(201,0));
    
    }
}
