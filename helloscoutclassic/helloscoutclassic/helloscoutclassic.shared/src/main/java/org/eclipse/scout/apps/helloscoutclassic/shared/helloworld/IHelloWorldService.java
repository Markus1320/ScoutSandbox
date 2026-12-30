package org.eclipse.scout.apps.helloscoutclassic.shared.helloworld;

import org.eclipse.scout.rt.platform.service.IService;
import org.eclipse.scout.rt.shared.TunnelToServer;

import org.eclipse.scout.apps.helloscoutclassic.shared.helloworld.HelloWorldFormData;

/**
 * @author marku
 */
@TunnelToServer
public interface IHelloWorldService extends IService {
      HelloWorldFormData load(HelloWorldFormData input);
}
