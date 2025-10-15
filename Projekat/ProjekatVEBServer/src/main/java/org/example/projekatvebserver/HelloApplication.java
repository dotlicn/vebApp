package org.example.projekatvebserver;

import org.example.projekatvebserver.repository.category.CategoryRepository;
import org.example.projekatvebserver.repository.category.MySqlCategoryRepository;
import org.example.projekatvebserver.repository.comment.CommentRepository;
import org.example.projekatvebserver.repository.comment.MySqlCommentRepository;
import org.example.projekatvebserver.repository.event.EventRepository;
import org.example.projekatvebserver.repository.event.MySqlEventRepository;
import org.example.projekatvebserver.repository.rsvp.MySqlRsvpRepository;
import org.example.projekatvebserver.repository.rsvp.RsvpRepository;
import org.example.projekatvebserver.repository.user.MySqlUserRepository;
import org.example.projekatvebserver.repository.user.UserRepository;
import org.example.projekatvebserver.service.*;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

import javax.inject.Singleton;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath("/api")
public class HelloApplication extends ResourceConfig {

    public HelloApplication() {

        property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);

        AbstractBinder binder = new AbstractBinder() {
            @Override
            protected void configure() {

                bind(MySqlUserRepository.class).to(UserRepository.class).in(Singleton.class);
                bindAsContract(UserService.class).in(Singleton.class);


                bind(MySqlCategoryRepository.class).to(CategoryRepository.class).in(Singleton.class);
                bindAsContract(CategoryService.class).in(Singleton.class);

                bind(MySqlEventRepository.class).to(EventRepository.class).in(Singleton.class);
                bindAsContract(EventService.class).in(Singleton.class);

                bind(MySqlCommentRepository.class).to(CommentRepository.class).in(Singleton.class);
                bindAsContract(CommentService.class).in(Singleton.class);

                bind(MySqlRsvpRepository.class).to(RsvpRepository.class).in(Singleton.class);
                bindAsContract(RsvpService.class).in(Singleton.class);
            }
        };
        register(binder);


        packages("org.example.projekatvebserver.resources");
        register(org.example.projekatvebserver.filters.AuthFilter.class);
        register(org.example.projekatvebserver.filters.Cors.class);

    }
}