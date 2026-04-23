package com.bootcamp.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;

import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;

import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;

import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class HelloWorldModel {

    @ValueMapValue
    private String message;

    @SlingObject
    private Resource resource;

    public String getMessage() {

        if (message != null) {
            return message;
        }

        PageManager pageManager = resource.getResourceResolver().adaptTo(PageManager.class);
        Page page = pageManager.getContainingPage(resource);

        return "Resource type is: " + resource.getResourceType() +
               " | Page path is: " + (page != null ? page.getPath() : "no-page");
    }

    public String getUpperCaseMessage() {
        String msg = getMessage();
        return (msg != null) ? msg.toUpperCase() : "NENHUMA MENSAGEM";
    }
}