import {ObjectFactory} from '@eclipse-scout/core';

export * from './App';
export * from './objectFactories';
export * from './desktop/Desktop';
export * from './desktop/DataOutline';
export * from './rest/AbstractItemResponse';
export * from './rest/AbstractRestClient';
export * from './customer/CustomerDo';
export * from './customer/CustomerForm';
export * from './customer/CustomerResponse';
export * from './customer/CustomerRestClient';
export * from './customer/CustomerRestrictionDo';
export * from './customer/CustomerSearchForm';
export * from './customer/CustomerTablePage';
export * from './customer/CustomerLookupCall';
export * from './ticket/TicketDo';
export * from './ticket/TicketForm';
export * from './ticket/TicketResponse';
export * from './ticket/TicketRestClient';
export * from './ticket/TicketRestrictionDo';
export * from './ticket/TicketSearchForm';
export * from './ticket/TicketTablePage';
export * from './ticket/TicketPriorityLookupCall';
export * from './ticket/TicketStatusLookupCall';

import * as self from './index';
export default self;
ObjectFactory.get().registerNamespace('helloscoutjs', self);
