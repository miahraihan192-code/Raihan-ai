import bpy
from mathutils import Vector

bpy.ops.object.select_all(action='SELECT')
bpy.ops.object.delete(use_global=False)

def material(name, color):
    m = bpy.data.materials.new(name)
    m.diffuse_color = (*color, 1)
    return m

red = material("Red Hoodie", (0.8, 0.025, 0.04))
black = material("Black", (0.025, 0.025, 0.035))
white = material("White", (0.9, 0.9, 0.9))
skin = material("Face", (1.0, 0.65, 0.4))
green = material("Ground", (0.08, 0.3, 0.12))

def sphere(name, loc, scale, mat):
    bpy.ops.mesh.primitive_uv_sphere_add(segments=32, ring_count=16, location=loc)
    o = bpy.context.object
    o.name = name
    o.scale = scale
    o.data.materials.append(mat)
    bpy.ops.object.shade_smooth()
    return o

def rod(name, a, b, radius, mat):
    a, b = Vector(a), Vector(b)
    d = b - a
    mid = (a + b) / 2
    bpy.ops.mesh.primitive_cylinder_add(
        vertices=24, radius=radius, depth=d.length, location=mid
    )
    o = bpy.context.object
    o.name = name
    o.rotation_mode = 'QUATERNION'
    o.rotation_quaternion = d.to_track_quat('Z', 'Y')
    o.data.materials.append(mat)
    bpy.ops.object.shade_smooth()
    return o

# Cartoon hero
sphere("Head", (0, 0, 2.35), (0.48, 0.42, 0.48), skin)
sphere("Hair", (0, 0.02, 2.72), (0.48, 0.43, 0.2), black)
sphere("Body Hoodie", (0, 0, 1.45), (0.52, 0.34, 0.72), red)

# Eyes
sphere("Left Eye", (-0.17, -0.385, 2.4), (0.055, 0.035, 0.075), black)
sphere("Right Eye", (0.17, -0.385, 2.4), (0.055, 0.035, 0.075), black)

# Arms
rod("Left Arm", (-0.4, 0, 1.85), (-0.78, 0, 1.2), 0.13, red)
rod("Right Arm", (0.4, 0, 1.85), (0.78, 0, 1.2), 0.13, red)

# Legs and shoes
rod("Left Leg", (-0.2, 0, 0.85), (-0.25, 0, 0.15), 0.16, black)
rod("Right Leg", (0.2, 0, 0.85), (0.25, 0, 0.15), 0.16, black)
sphere("Left Shoe", (-0.28, -0.1, 0.1), (0.25, 0.35, 0.12), white)
sphere("Right Shoe", (0.28, -0.1, 0.1), (0.25, 0.35, 0.12), white)

# Ground
bpy.ops.mesh.primitive_plane_add(size=200, location=(0, 0, -0.04))
bpy.context.object.data.materials.append(green)

# Camera
bpy.ops.object.camera_add(location=(5, -9, 4))
cam = bpy.context.object
cam.rotation_euler = (Vector((0, 0, 1.4)) - cam.location).to_track_quat('-Z', 'Y').to_euler()
cam.data.type = 'ORTHO'
cam.data.ortho_scale = 5.2
bpy.context.scene.camera = cam

# Lighting
bpy.ops.object.light_add(type='AREA', location=(0, -5, 7))
light = bpy.context.object
light.data.energy = 900
light.data.shape = 'DISK'
light.data.size = 5

scene = bpy.context.scene
scene.scene.render.engine = 'BLENDER_EEVEE_NEXT'
scene.render.resolution_x = 720
scene.render.resolution_y = 1280
scene.render.resolution_percentage = 100
scene.render.image_settings.file_format = 'PNG'
scene.render.filepath = '/tmp/raihan_test.png'
scene.camera.data.lens = 50

bpy.ops.render.render(write_still=True)
print("RAIHAN BLENDER TEST RENDER COMPLETE")
