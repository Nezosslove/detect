package com.gdctjt.core.propertyeditors;
import org.springframework.beans.propertyeditors.PropertiesEditor;

/**
 *  防止Double类型变成科学计数法
 * @author gongjuncheng
 * @date 2019-07-01 09:15:27
 */
public class DoubleEditor extends PropertiesEditor
{
	@Override  
    public void setAsText(String text) throws IllegalArgumentException
	{  
        if (text == null || text.equals("")) {  
            text = "0";  
        }  
        setValue(Double.parseDouble(text));  
    }  
  
    @Override  
    public String getAsText() {  
        return getValue().toString();  
    }  
}
