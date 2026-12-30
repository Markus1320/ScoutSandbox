package org.eclipse.scout.apps.helloscoutclassic.server.helloworld;

import org.eclipse.scout.rt.platform.security.User;

import org.eclipse.scout.apps.helloscoutclassic.shared.helloworld.HelloWorldFormData;
import org.eclipse.scout.apps.helloscoutclassic.shared.helloworld.IHelloWorldService;

/**
 * @author marku
 */
public class HelloWorldService implements IHelloWorldService {

  @Override
  public HelloWorldFormData load(HelloWorldFormData input) {
    StringBuilder msg = new StringBuilder();
    msg.append("Hello ").append(User.currentUserId()).append('!');
    input.getMessage().setValue(msg.toString());
    input.getText().setValue("This text also comes from the server");
    return input;
  }
}
