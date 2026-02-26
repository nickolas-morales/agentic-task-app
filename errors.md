# Task API — Error Memory Log

> **AI Directive:** Before fixing any bug, search this file for similar issues.
> After fixing a bug, add a new entry below.

---

### 2025-02-25: 500 error on GET /api/v1/tasks/{id} with non-existent ID
**Symptom:** Unhandled NoSuchElementException returning raw 500 to client  
**Root Cause:** `.get()` called directly on Optional without `.orElseThrow()`  
**Fix:** Changed to `.orElseThrow(() -> new TaskNotFoundException(id))` with custom exception handled by GlobalExceptionHandler  
**Files:** TaskService.java, TaskNotFoundException.java, GlobalExceptionHandler.java  
**Pattern:** Always use `.orElseThrow()` on Optional returns from repository — never `.get()`

---

### 2025-02-25: Validation errors returning raw Spring default error format
**Symptom:** POST with invalid body returns Spring's default error format instead of our structured format  
**Root Cause:** No handler for MethodArgumentNotValidException in GlobalExceptionHandler  
**Fix:** Added `@ExceptionHandler(MethodArgumentNotValidException.class)` that extracts field errors into our standard format  
**Files:** GlobalExceptionHandler.java  
**Pattern:** Every new exception type needs a handler in GlobalExceptionHandler to maintain consistent error responses