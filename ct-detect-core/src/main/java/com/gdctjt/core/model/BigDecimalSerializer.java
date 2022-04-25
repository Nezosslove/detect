package com.gdctjt.core.model;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.gdctjt.core.utils.Util;

import java.io.IOException;
import java.math.BigDecimal;

  /**
   * BigDecimal类型的序列化.
   * @author liyuci
   * @date 2022-03-21 10:55:30
   */
  public class BigDecimalSerializer extends JsonSerializer<BigDecimal>
  {

    @Override
    public void serialize(BigDecimal bigDecimal, JsonGenerator generator, SerializerProvider provider) throws IOException
    {
        if(Util.blank.isNotBlank(bigDecimal))
        {
            // 去除后面小数点后面的0，并消除科学记数法展示
            String value = bigDecimal.stripTrailingZeros().toPlainString();
            generator.writeNumber(value);
        }
        else
        {
            generator.writeNumber(bigDecimal);
        }
    }

      @Override
      public void serializeWithType(BigDecimal value, JsonGenerator g, SerializerProvider provider, TypeSerializer typeSer) throws IOException
      {
          WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer.typeId(value, JsonToken.VALUE_STRING));
          serialize(value, g, provider);
          typeSer.writeTypeSuffix(g, typeIdDef);
      }
  }
