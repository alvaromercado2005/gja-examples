package cz.vutbr.fit.gja.l02.service;

import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("l02ItemBean")
@RequestScoped
public class ItemBean {

    @Inject
    private ItemService itemService;

    private String newItemName;

    public List<String> getItems() {
        return itemService.getItems();
    }

    public String addItem() {
        itemService.addItem(newItemName);
        newItemName = ""; // Clear input field after adding
        return "items.xhtml?faces-redirect=true";
    }

    public String getNewItemName() {
        return newItemName;
    }

    public void setNewItemName(String newItemName) {
        this.newItemName = newItemName;
    }
}