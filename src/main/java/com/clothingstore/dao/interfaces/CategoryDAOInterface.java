package com.clothingstore.dao.interfaces;

import com.clothingstore.model.Category;
import java.util.ArrayList;

public interface CategoryDAOInterface {
    ArrayList<Category> fetchAllCategories();
    boolean insertCategory(String name, String gender, String description);
    boolean deleteCategory(int categoryId);
}
