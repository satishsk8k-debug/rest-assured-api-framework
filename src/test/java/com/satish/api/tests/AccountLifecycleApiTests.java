package com.satish.api.tests;

import com.satish.api.constants.Endpoints;
import com.satish.api.models.Account;
import com.satish.api.utils.AccountDataFactory;
import com.satish.api.utils.AccountFormMapper;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

/**
 * One self-contained lifecycle test: create -> fetch -> update -> delete.
 * The public demo API is shared; use synthetic data only.
 */
public class AccountLifecycleApiTests extends BaseApiTest {

    @Test(description = "TC_API_010 - Create, read, update and delete a demo account",
          groups = {"lifecycle"}, priority = 1)
    public void TC_API_010_accountLifecycle() {
        Account account = AccountDataFactory.newAccount();
        Map<String, Object> form = AccountFormMapper.toForm(account);

        Response create = api.postForm(Endpoints.CREATE_ACCOUNT, form);
        Assert.assertEquals(create.statusCode(), 201, "Create account response: " + create.asString());
        Assert.assertTrue(create.asString().contains("User created!"));

        Response read = api.get(Endpoints.USER_DETAIL, Map.of("email", account.getEmail()));
        Assert.assertEquals(read.statusCode(), 200, "Read account response: " + read.asString());
        Assert.assertTrue(read.asString().contains(account.getEmail()));

        form.put("name", "PortfolioUserUpdated");
        Response update = api.putForm(Endpoints.UPDATE_ACCOUNT, form);
        Assert.assertEquals(update.statusCode(), 200, "Update account response: " + update.asString());
        Assert.assertTrue(update.asString().contains("User updated!"));

        Response delete = api.deleteForm(Endpoints.DELETE_ACCOUNT,
                Map.of("email", account.getEmail(), "password", account.getPassword()));
        Assert.assertEquals(delete.statusCode(), 200, "Delete account response: " + delete.asString());
        Assert.assertTrue(delete.asString().contains("Account deleted!"));
    }
}
