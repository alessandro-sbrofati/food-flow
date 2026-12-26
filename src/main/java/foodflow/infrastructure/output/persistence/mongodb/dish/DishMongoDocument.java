package foodflow.infrastructure.output.persistence.mongodb.dish;

import foodflow.domain.model.Ingredient;
import foodflow.domain.model.Macros;
import org.springframework.data.mongodb.core.annotation.Collation;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "dishes")
public class DishMongoDocument {
    @MongoId(FieldType.OBJECT_ID)
    private String  dishId;
    @Field("dish_name")
    private String dishName;
    @Field("ingredients")
    private List<Ingredient> ingredients = new ArrayList<>();
    @Field("total_macros_dish")
    private Macros totalMacrosDish;


}
