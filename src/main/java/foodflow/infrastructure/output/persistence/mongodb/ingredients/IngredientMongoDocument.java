package foodflow.infrastructure.output.persistence.mongodb.ingredients;

import foodflow.domain.enums.IngredientType;
import foodflow.domain.model.Macros;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.mapping.MongoId;
@Data
@Document(collection = "ingredient")
public class IngredientMongoDocument {

    @MongoId(FieldType.OBJECT_ID)
    private String  ingredientId ;
    @Field("ingredient_name")
    private String ingredientName;
    @Field("ingredient_type")
    private IngredientType type;
    @Field ("macros")
    private Macros macros ;
    @Field("grams")
    private double grams;
}
